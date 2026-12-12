package dev.josesanchez.smsgateway.legacy;

import java.sql.Connection;
import java.sql.Statement;

import org.springframework.stereotype.Component;

@Component
public class ReceiptProcessor {

    // body looks like: ref=C-1234abcd&status=DELIVRD&to=+61400111222
    public boolean process(String body) {
        AuditTrail.add("receipt " + body);
        String ref = null;
        String stat = null;
        String to = null;
        String[] parts = body.split("&");
        for (int i = 0; i < parts.length; i++) {
            String[] kv = parts[i].split("=");
            if (kv[0].equals("ref")) ref = kv[1];
            if (kv[0].equals("status")) stat = kv[1];
            if (kv[0].equals("to")) to = kv[1];
        }
        if (to != null && !to.matches("^\\+[0-9]{10,15}$")) {
            System.out.println("ERROR receipt has bad number " + to);
            return false;
        }
        String newStatus;
        if (stat.equals("DELIVRD")) {
            newStatus = "DELIVERED";
        } else if (stat.equals("UNDELIV") || stat.equals("REJECTD") || stat.equals("EXPIRED")) {
            newStatus = "FAILED";
        } else {
            return true;
        }
        try {
            Connection c = DbUtil.getConnection();
            Statement st = c.createStatement();
            int rows = st.executeUpdate("UPDATE sms_message SET status = '" + newStatus + "', failure_reason = "
                    + (newStatus.equals("FAILED") ? "'" + stat + "'" : "null")
                    + ", updated_at = now() WHERE carrier_ref = '" + ref + "'");
            st.close();
            c.close();
            System.out.println("INFO receipt " + ref + " -> " + newStatus + " (" + rows + " rows)");
        } catch (Exception e) {
        }
        ReceiptListeners.fire(ref, newStatus);
        return true;
    }
}
