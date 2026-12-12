package dev.josesanchez.smsgateway.legacy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ReceiptListeners {

    public static List LISTENERS = new ArrayList();

    public static void register(ReceiptListener l) {
        LISTENERS.add(l);
    }

    public static void fire(String carrierRef, String status) {
        Iterator it = LISTENERS.iterator();
        while (it.hasNext()) {
            ReceiptListener l = (ReceiptListener) it.next();
            l.onReceipt(carrierRef, status);
        }
    }
}
