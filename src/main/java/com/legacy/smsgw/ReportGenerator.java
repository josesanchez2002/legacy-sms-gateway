package com.legacy.smsgw;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Billing report for Finance. Columns: supplier, messages, segments, revenue
 */
public class ReportGenerator {

    public String supplierReport(List msgs) {
        Map<String, Double> revenue = new HashMap<String, Double>();
        Map<String, Integer> count = new HashMap<String, Integer>();
        Map<String, Integer> segs = new HashMap<String, Integer>();

        for (int i = 0; i < msgs.size(); i++) {
            Message m = (Message) msgs.get(i);
            String s = m.supplier;
            if (revenue.get(s) == null) {
                revenue.put(s, 0.0);
                count.put(s, 0);
                segs.put(s, 0);
            }
            revenue.put(s, revenue.get(s) + m.cost);
            count.put(s, count.get(s) + 1);
            segs.put(s, segs.get(s) + 1);
        }

        String out = "supplier,messages,segments,revenue,generated\n";
        for (String s : revenue.keySet()) {
            out = out + s + "," + count.get(s) + "," + segs.get(s) + "," + revenue.get(s) + "\n";
        }
        return out;
    }

    public String messageReport(List msgs) {
        String out = "id,to,body,status,created,delivered\n";
        for (int i = 0; i < msgs.size(); i++) {
            Message m = (Message) msgs.get(i);
            out = out + m.id + "," + m.to + "," + m.body + "," + m.status + ","
                    + Utils.fmt(m.getCreatedAt()) + "," + Utils.fmt(m.getDeliveredAt()) + "\n";
        }
        return out;
    }
}
