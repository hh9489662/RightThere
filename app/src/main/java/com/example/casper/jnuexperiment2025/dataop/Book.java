package com.example.casper.jnuexperiment2025.dataop;

import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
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