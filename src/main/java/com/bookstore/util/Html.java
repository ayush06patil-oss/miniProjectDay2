package com.bookstore.util;

public final class Html {
    private Html() {}

    public static String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    public static String money(double amount) {
        return String.format(java.util.Locale.US, "Rs. %.2f", amount);
    }
}
