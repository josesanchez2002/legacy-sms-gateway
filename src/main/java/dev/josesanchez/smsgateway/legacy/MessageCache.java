package dev.josesanchez.smsgateway.legacy;

import java.util.HashMap;
import java.util.Map;

// Speeds up status lookups so we don't hit the database every time.
public class MessageCache {

    private static Map cache = new HashMap();

    public static void put(String id, SmsRecord r) {
        cache.put(id, r);
    }

    public static SmsRecord get(String id) {
        return (SmsRecord) cache.get(id);
    }

    public static int size() {
        return cache.size();
    }
}
