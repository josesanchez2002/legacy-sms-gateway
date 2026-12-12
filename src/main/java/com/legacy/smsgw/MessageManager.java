package com.legacy.smsgw;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Main class for everything to do with messages.
 * Validates, prices, sends, bills, purges.
 */
public class MessageManager {

    private DbHelper db = DbHelper.getInstance();
    private SupplierGateway gateway = new SupplierGateway();
    private int counter = 0;

    public List<Message> createMessages(String customerId, List<String> numbers, String body) {
        List<Message> result = new ArrayList<Message>();
        Customer c = db.getCustomer(customerId);
        for (String n : numbers) {
            String num = Utils.normalise(n);
            if (!Utils.isValidNumber(num)) {
                System.out.println("invalid number " + n);
                continue;
            }
            counter++;
            Message m = new Message("m-" + counter, customerId, num, body);
            m.segments = Utils.calcSegments(body);
            m.cost = price(c, m);
            result.add(m);
        }
        // remove duplicates
        Set<Message> unique = new HashSet<Message>(result);
        return new ArrayList<Message>(unique);
    }

    public double price(Customer c, Message m) {
        double price = 0;
        if (c.getCountry() == "AU") {
            price = 0.05;
        } else if (c.getCountry() == "NZ") {
            price = 0.07;
        } else {
            price = 0.15;
        }
        // international destination surcharge
        if (!m.to.startsWith("+61") && !m.to.startsWith("+64")) {
            price = price + 0.10;
        }
        return price * m.segments;
    }

    public void sendBatch(List<Message> msgs) {
        ExecutorService ex = Executors.newFixedThreadPool(4);
        for (final Message m : msgs) {
            ex.submit(new Runnable() {
                public void run() {
                    sendOne(m);
                }
            });
        }
        ex.shutdown();
        try {
            ex.awaitTermination(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
        }
    }

    public void sendOne(Message m) {
        Customer c = db.getCustomer(m.customerId);
        if (c.quotaReached()) {
            System.out.println("quota reached for " + c.getId());
            m.status = "FAILED";
            return;
        }
        if (c.getBalance() < m.cost) {
            System.out.println("no credit " + c.getId());
            m.status = "FAILED";
            return;
        }
        // bill first so we don't forget
        c.setBalance(c.getBalance() - m.cost);
        c.setSentThisMonth(c.getSentThisMonth() + 1);
        db.saveMessage(m);

        for (int i = 0; i < 3; i++) {
            try {
                m.supplier = gateway.send(m);
                m.status = "SENT";
                db.incStat("sent");
                break;
            } catch (Exception e) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ie) {
                }
            }
        }
    }

    public void purgeFailed() {
        List msgs = db.getMessages();
        for (Object o : msgs) {
            Message m = (Message) o;
            if (m.status.equals("FAILED")) {
                msgs.remove(m);
            }
        }
    }
}
