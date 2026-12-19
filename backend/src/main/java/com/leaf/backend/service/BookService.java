package com.leaf.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leaf.backend.model.Book;

@Service 
public class BookService {
    private final List< Book> books = List.of(
        new Book(1L, "Atomic Habits", "James Clear",
            "Small changes can lead to remarkable results.",
            "Self Help"),

        new Book(2L, "Zero to One", "Peter Thiel",
            "Building innovative businesses.",
            "Business"),

        new Book(3L, "The Psychology of Money", "Morgan Housel",
            "Understanding the relationship between money and behaviour.",
            "Finance")
    );
    
    public List<Book>   getAllBooks() {
        return books;
    }
}
