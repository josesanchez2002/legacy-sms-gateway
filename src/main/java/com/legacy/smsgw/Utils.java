package com.legacy.smsgw;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Utils {

    public static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String fmt(Date d) {
        if (d == null) return "";
        return SDF.format(d);
    }

    public static Date parse(String s) {
        try {
            return SDF.parse(s);
        } catch (Exception e) {
            return null;
        }
    }

    // converts local AU numbers to international format
    public static String normalise(String n) {
        if (n == null) return null;
        n = n.replace(" ", "");
        if (n.startsWith("04")) {
            return "+61" + n.substring(1);
        }
        if (n.startsWith("61")) {
            return "+" + n;
        }
        return n;
    }

    public static boolean isValidNumber(String n) {
        if (n == null) return false;
        if (n.startsWith("+61") && n.length() == 12) return true;
        if (n.startsWith("+64") && n.length() >= 11) return true;
        if (n.startsWith("+")) return true;
        return false;
    }

    // SMS is 160 chars, after that each part is 153 because of the UDH header
    public static int calcSegments(String body) {
        if (body == null) return 0;
        int len = body.length();
        if (len <= 160) return 1;
        return len / 153 + 1;
    }
}
