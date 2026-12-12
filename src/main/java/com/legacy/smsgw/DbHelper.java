package com.legacy.smsgw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

/**
 * "Database". Was going to be Oracle, never happened.
 */
public class DbHelper {

    private static DbHelper instance;

    public static String DB_URL = "jdbc:oracle:thin:@prod-db01:1521:SMSGW";
    public static String DB_USER = "smsgw_app";
    public static String DB_PASS = "Winter2014!";

    private Hashtable customers = new Hashtable();
    private Vector messages = new Vector();
    public Map<String, Integer> stats = new HashMap<String, Integer>();

    private DbHelper() {
        stats.put("sent", 0);
        stats.put("failed", 0);
        stats.put("delivered", 0);
    }

    public static DbHelper getInstance() {
        if (instance == null) {
            instance = new DbHelper();
        }
        return instance;
    }

    // only for tests
    public static void reset() {
        instance = null;
    }

    public void loadCustomers(String path) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                Customer c = new Customer(p[0], p[1], p[2], Double.parseDouble(p[3]),
                        Integer.valueOf(p[4]), Integer.valueOf(p[5]));
                customers.put(p[0], c);
            }
        } catch (Exception e) {
            // ignore
        }
    }

    public void addCustomer(Customer c) {
        customers.put(c.getId(), c);
    }

    public Customer getCustomer(String id) {
        return (Customer) customers.get(id);
    }

    public int customerCount() {
        return customers.size();
    }

    public void saveMessage(Message m) {
        messages.add(m);
    }

    public Vector getMessages() {
        return messages;
    }

    public Message findMessage(String id) {
        for (int i = 0; i < messages.size(); i++) {
            Message m = (Message) messages.get(i);
            if (m.id.equals(id)) {
                return m;
            }
        }
        return null;
    }

    public void incStat(String key) {
        stats.put(key, stats.get(key) + 1);
    }
}
