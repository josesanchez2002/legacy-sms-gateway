package com.legacy.smsgw;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Processes delivery receipts (DLRs) dropped by the SMPP binds into a file.
 * Format: msgId|stat|supplier|doneDate
 */
public class DlrProcessor {

    private DbHelper db = DbHelper.getInstance();

    public int processFile(String path) {
        int count = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                processLine(line);
                count++;
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public void processLine(String line) {
        try {
            String[] parts = line.split("\\|");
            Message m = db.findMessage(parts[0]);
            String stat = parts[1];
            if (stat.equals("DELIVRD")) {
                m.status = "DELIVERED";
                db.incStat("delivered");
            } else if (stat.equals("UNDELIV")) {
                m.status = "UNDELIV";
            } else {
                m.status = "FAILED";
                db.incStat("failed");
            }
            m.supplier = parts[2];
            m.deliveredAt = Utils.parse(parts[3]);
        } catch (Exception e) {
            // bad line, skip
        }
    }
}
