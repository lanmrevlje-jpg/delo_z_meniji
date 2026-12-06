package com.example.delo_z_meniji;

import java.io.Serializable;

public class Movie implements Serializable {
    private long id;
    private String title;
    private String category; // "Akcija", "Drama", "Sci-Fi"
    private String description;
    private double rating;
    private int durationMinutes;
    private boolean isFavorite;
    private int imageResId;

    public Movie(long id, String title, String category, String description, double rating, int durationMinutes, boolean isFavorite, int imageResId) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.rating = rating;
        this.durationMinutes = durationMinutes;
        this.isFavorite = isFavorite;
        this.imageResId = imageResId;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }

    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
}
