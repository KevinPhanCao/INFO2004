package com.example.backend.util;

import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;

public class RichText {
    public static String sanitizeHTML(String html) {
        return Jsoup.clean(html, Whitelist.relaxed());
    }
}
