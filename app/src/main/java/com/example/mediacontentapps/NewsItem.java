package com.example.mediacontentapps;

public class NewsItem {
    private final String id;
    private final String title;
    private final String category;
    private final String description;
    private final int imageResId;
    private final boolean isFeatured;

    public NewsItem(String id, String title, String category, String description,
                    int imageResId, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.imageResId = imageResId;
        this.isFeatured = isFeatured;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public boolean isFeatured() {
        return isFeatured;
    }
}
