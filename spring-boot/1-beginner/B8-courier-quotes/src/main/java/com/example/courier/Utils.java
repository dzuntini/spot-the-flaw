package com.example.courier;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Utils {

    public static String lastError;

    private static final SimpleDateFormat FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static double calc(double w, int t, boolean b) {
        double p = 4.9;
        if (w > 31.5) {
            lastError = "KO";
            return -1;
        }
        if (w > 5) {
            p = p + (w - 5) * 0.85;
        }
        if (t == 2) {
            p = p * 1.5;
        }
        if (t == 3) {
            p = p * 2.35;
        }
        if (b) {
            p = p + 2;
        }
        return round(p * 1.2);
    }

    public static String label(int t) {
        if (t == 1) {
            return "Standard";
        }
        if (t == 2) {
            return "International";
        }
        return "Express";
    }

    public static double round(double d) {
        return Math.round(d * 100) / 100.0;
    }

    public static boolean isValid(String s) {
        return s != null && s.length() == 5;
    }

    public static String today() {
        return FORMAT.format(new Date());
    }

    public static String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
