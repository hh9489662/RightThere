package com.example.casper.jnuexperiment2025;

public class Book {
    // 加final：初始化后不可修改，符合图书信息的不变特性
    private final String title;
    private final int coverResourceId;

    // 构造方法：初始化书名和封面资源
    public Book(String title, int coverResourceId) {
        this.title = title;
        this.coverResourceId = coverResourceId;
    }

    // 返回封面资源ID的getter方法
    public int getCoverResourceId() {
        return coverResourceId;
    }

    // 返回书名的getter方法
    public String getTitle() {
        return title;
    }
}