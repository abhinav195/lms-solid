package com.example.lms.domain;

import java.util.*;

public final class Book {
    private final UUID id;
    private final String isbn;
    private final String title;
    private final String author;
    private final Set<String> tags;

    public Book(UUID id, String isbn, String title, String author, Set<String> tags) {
        this.id = Objects.requireNonNull(id);
        this.isbn = Objects.requireNonNull(isbn);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.tags = tags == null ? Set.of() : Set.copyOf(tags);
    }
    public Book(String isbn, String title, String author, Set<String> tags) {
        this(UUID.randomUUID(), isbn, title, author, tags);
    }

    public UUID getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Set<String> getTags() { return tags; }
}
