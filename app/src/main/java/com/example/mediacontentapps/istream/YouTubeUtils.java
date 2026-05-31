package com.example.mediacontentapps.istream;

import android.net.Uri;

public class YouTubeUtils {
    public static String extractVideoId(String url) {
        if (url == null || url.trim().isEmpty()) {
            return "";
        }
        try {
            Uri uri = Uri.parse(url.trim());
            String scheme = uri.getScheme();
            if (scheme == null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
                return "";
            }
            String host = uri.getHost();
            if (host == null) {
                return "";
            }
            if (host.equals("youtu.be") || host.endsWith(".youtu.be")) {
                return cleanVideoId(uri.getLastPathSegment());
            }
            if (host.contains("youtube.com")) {
                String id = uri.getQueryParameter("v");
                if (id != null && !id.trim().isEmpty()) {
                    return cleanVideoId(id);
                }
            }
        } catch (Exception ignored) {
            return "";
        }
        return "";
    }

    public static boolean isValidYouTubeUrl(String url) {
        return !extractVideoId(url).isEmpty();
    }

    public static String normaliseUrl(String url) {
        String videoId = extractVideoId(url);
        if (videoId.isEmpty()) {
            return "";
        }
        return "https://www.youtube.com/watch?v=" + videoId;
    }

    public static String buildPlayerHtml(String videoId) {
        return "<html><body style='margin:0;background:#000;'>" +
                "<iframe width='100%' height='100%' src='https://www.youtube.com/embed/" + videoId +
                "?autoplay=0&playsinline=1&rel=0' frameborder='0' " +
                "allow='accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share' allowfullscreen></iframe>" +
                "</body></html>";
    }

    private static String cleanVideoId(String value) {
        if (value == null) {
            return "";
        }
        String cleaned = value.replaceAll("[^A-Za-z0-9_-]", "");
        return cleaned.length() == 11 ? cleaned : "";
    }
}
