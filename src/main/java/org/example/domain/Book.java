package org.example.domain;

import java.util.Objects;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final double price;

    public Book(String id, String title, String author, double price) {
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.price = Objects.requireNonNull(price);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }
}
