package com.example.mediacontentapps;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class BookmarkManager {
    private static final String PREF_NAME = "bookmarked_stories";
    private static final String KEY_BOOKMARK_IDS = "bookmark_ids";

    public static boolean saveBookmark(Context context, String storyId) {
        Set<String> bookmarkedIds = getBookmarkedIds(context);
        if (bookmarkedIds.contains(storyId)) {
            return false;
        }
        bookmarkedIds.add(storyId);
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putStringSet(KEY_BOOKMARK_IDS, bookmarkedIds).apply();
        return true;
    }

    public static boolean isBookmarked(Context context, String storyId) {
        return getBookmarkedIds(context).contains(storyId);
    }

    public static boolean removeBookmark(Context context, String storyId) {
        Set<String> bookmarkedIds = getBookmarkedIds(context);
        if (!bookmarkedIds.contains(storyId)) {
            return false;
        }
        bookmarkedIds.remove(storyId);
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putStringSet(KEY_BOOKMARK_IDS, bookmarkedIds).apply();
        return true;
    }

    public static Set<String> getBookmarkedIds(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return new HashSet<>(prefs.getStringSet(KEY_BOOKMARK_IDS, new HashSet<>()));
    }
}
