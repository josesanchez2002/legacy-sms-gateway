package dev.josesanchez.smsgateway.legacy;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.stereotype.Component;

@Component
public class SmsManager {

    public static int MAX_LEN = 160;

    // send an sms. returns the record, or null if it was not valid
    public SmsRecord sendSms(String to, String text) throws Exception {
        AuditTrail.add("sendSms to=" + to);
        System.out.println(AuditTrail.FMT.format(new Date()) + " INFO sending sms to " + to + " text=" + text);

        // validate
        if (to == null || to.trim().equals("")) {
            System.out.println("ERROR no number");
            return null;
        }
        to = to.trim().replace(" ", "").replace("-", "");
        if (!to.matches("^\\+?[0-9]{8,15}$")) {
            System.out.println("ERROR bad number " + to);
            return null;
        }
        if (!to.startsWith("+")) {
            if (to.startsWith("0")) {
                to = "+61" + to.substring(1);
            } else {
                to = "+" + to;
            }
        }
        if (text == null) {
            text = "";
        }
        if (text.length() > MAX_LEN) {
            text = text.substring(0, MAX_LEN);
        }

        // save
        String id = UUID.randomUUID().toString();
        SmsRecord rec = new SmsRecord(id, to, text, "QUEUED");
        Connection c = DbUtil.getConnection();
        Statement st = c.createStatement();
        st.executeUpdate("INSERT INTO sms_message (id, to_number, body, status) VALUES ('" + id + "', '" + to
                + "', '" + text + "', 'QUEUED')");
        st.close();
        c.close();
        MessageCache.put(id, rec);

        // send to carrier
        String ref = CarrierConnection.getInstance().send(to, text);
        if (ref != null) {
            rec.status = "SENT";
            rec.carrierRef = ref;
            Connection c2 = DbUtil.getConnection();
            Statement st2 = c2.createStatement();
            st2.executeUpdate("UPDATE sms_message SET status = 'SENT', carrier_ref = '" + ref
                    + "', updated_at = now() WHERE id = '" + id + "'");
            st2.close();
            c2.close();
            AuditTrail.add("sent id=" + id + " ref=" + ref);
            System.out.println("INFO sent " + id + " ref " + ref);
        }

        // tell anyone interested when the receipt arrives
        final SmsRecord r = rec;
        final ExecutorService notifier = Executors.newFixedThreadPool(2);
        notifier.submit(new Runnable() {
            public void run() {
                AuditTrail.add("waiting for receipt id=" + r.id);
            }
        });
        ReceiptListeners.register(new ReceiptListener() {
            public void onReceipt(String carrierRef, final String status) {
                if (carrierRef.equals(r.carrierRef)) {
                    notifier.submit(new Runnable() {
                        public void run() {
                            System.out.println("INFO receipt for " + r.id + " (" + r.to + "): " + status);
                        }
                    });
                }
            }
        });

        return rec;
    }

    // look up a message. returns null if not found
    public SmsRecord getStatus(String id) throws Exception {
        AuditTrail.add("getStatus id=" + id);
        SmsRecord cached = MessageCache.get(id);
        if (cached != null) {
            return cached;
        }
        Connection c = DbUtil.getConnection();
        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM sms_message WHERE id = '" + id + "'");
        if (!rs.next()) {
            System.out.println("WARN not found " + id);
            return null;
        }
        SmsRecord rec = new SmsRecord();
        rec.id = rs.getString("id");
        rec.to = rs.getString("to_number");
        rec.text = rs.getString("body");
        rec.status = rs.getString("status");
        rec.carrierRef = rs.getString("carrier_ref");
        rec.failureReason = rs.getString("failure_reason");
        rec.created = rs.getTimestamp("created_at");
        rs.close();
        st.close();
        c.close();
        MessageCache.put(id, rec);
        return rec;
    }

    // old resend job, used to run from cron
    public int resendQueued() throws Exception {
        int n = 0;
        Connection c = DbUtil.getConnection();
        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery("SELECT id, to_number, body FROM sms_message WHERE status = 'QUEUED'");
        while (rs.next()) {
            String ref = CarrierConnection.getInstance().send(rs.getString(2), rs.getString(3));
            if (ref != null) n++;
        }
        c.close();
        return n;
    }

    private String formatNumberOld(String n) {
        if (n.startsWith("0")) {
            return "+61" + n.substring(1);
        }
        return n;
    }
}
