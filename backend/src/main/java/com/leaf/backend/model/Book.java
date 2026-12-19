package com.leaf.backend.model;

public class Book {
    private Long id;
    private String title;
    private String author;
    private String description;
    private String genre;

    public Book(Long id, String title, String author,
                String description, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.description = description;
        this.genre = genre;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public String getGenre() {
        return genre;
    }
}
