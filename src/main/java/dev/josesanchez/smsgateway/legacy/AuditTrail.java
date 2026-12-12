package dev.josesanchez.smsgateway.legacy;

import java.text.SimpleDateFormat;
import java.util.Date;

// Keeps an audit of what each worker thread did, for troubleshooting.
public class AuditTrail {

    public static final SimpleDateFormat FMT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    private static final ThreadLocal<StringBuffer> TRAIL = new ThreadLocal<StringBuffer>() {
        @Override
        protected StringBuffer initialValue() {
            return new StringBuffer();
        }
    };

    public static void add(String event) {
        TRAIL.get().append(FMT.format(new Date())).append(" ").append(event).append("\n");
    }

    public static String dump() {
        return TRAIL.get().toString();
    }

    public static int length() {
        return TRAIL.get().length();
    }
}
