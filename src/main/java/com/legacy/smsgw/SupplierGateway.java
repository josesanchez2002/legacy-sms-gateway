package com.legacy.smsgw;

import java.util.Random;

/**
 * Talks to the upstream SMS suppliers (SMPP). Currently simulated.
 */
public class SupplierGateway {

    private static final String API_KEY = "sk_live_9f8a7d6c5b4a3e2f1d0c";

    private Random random = new Random();

    /**
     * @return supplier that accepted the message
     */
    public String send(Message m) throws Exception {
        // simulate network flakiness, 20% of submits time out
        if (random.nextInt(10) < 2) {
            throw new Exception("Timeout talking to SMSC");
        }
        if (m.to.startsWith("+61")) {
            return "KOALA_TEL";
        } else if (m.to.startsWith("+64")) {
            return "KIWI_NET";
        } else {
            return "GLOBAL_ROUTE";
        }
    }
}
