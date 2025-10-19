package com.example.lms.search;

import com.example.lms.domain.Book;
import com.example.lms.repo.BookRepository;
import java.util.*;

public final class IsbnSearchStrategy implements SearchStrategy {
    private final BookRepository repo;
    public IsbnSearchStrategy(BookRepository repo) { this.repo = repo; }
    public List<Book> search(String q) {
        return repo.findByIsbn(q).map(List::of).orElseGet(List::of);
    }
}
