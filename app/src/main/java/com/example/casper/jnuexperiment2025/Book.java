package com.example.casper.jnuexperiment2025;

public class Book {
    private final String title;
    private final double price;
    private final int coverResourceId;

    public Book(String title, double price, int coverResourceId) {
        this.title = title;
        this.price = price;
        this.coverResourceId = coverResourceId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getCoverResourceId() {
        return coverResourceId;
    }
}