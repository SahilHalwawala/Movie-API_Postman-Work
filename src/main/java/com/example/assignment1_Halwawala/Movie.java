package com.example.assignment1_Halwawala;

public class Movie {
    private String title;
    private int year;
    private String description;
    private double rating; // out of 10

    public Movie(String title, int year, String description, double rating) {
        this.title = title;
        this.year = year;
        this.description = description;
        this.rating = rating;
    }


    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}
