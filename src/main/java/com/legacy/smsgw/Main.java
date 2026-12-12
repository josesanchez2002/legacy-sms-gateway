package com.legacy.smsgw;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {
        DbHelper db = DbHelper.getInstance();
        db.loadCustomers("src/main/resources/customers.csv");
        System.out.println("Loaded " + db.customerCount() + " customers");

        MessageManager mm = new MessageManager();

        List<String> numbers = Arrays.asList("0412 345 678", "0412345678", "+61412345679",
                "021 555 1234", "+6421555123", "+447700900123", "0499 000 111");
        List<Message> msgs = mm.createMessages("C001",
                numbers, "Your appointment is confirmed for Tuesday 10am. Reply STOP to opt out.");
        System.out.println("Created " + msgs.size() + " messages");

        mm.sendBatch(msgs);

        // pretend the SMSCs came back with receipts
        DlrProcessor dlr = new DlrProcessor();
        dlr.processFile("src/main/resources/dlrs.txt");

        ReportGenerator rg = new ReportGenerator();
        System.out.println(rg.supplierReport(db.getMessages()));
        System.out.println(rg.messageReport(db.getMessages()));
        System.out.println("Stats: " + db.stats);
        System.out.println("C001 balance now " + db.getCustomer("C001").getBalance());

        mm.purgeFailed();
        System.out.println("Done");
    }
}
