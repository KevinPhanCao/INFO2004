package com.example.backend.util;

import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;

public class RichText {
    public static String sanitizeHTML(String html) {
        Whitelist whitelist = Whitelist.relaxed();

        // Allow src attributes on img tags
        whitelist.addAttributes("img", "src", "alt", "title");

        return Jsoup.clean(html, whitelist);
    }
}
