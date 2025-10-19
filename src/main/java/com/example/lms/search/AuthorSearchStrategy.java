package com.example.lms.search;

import com.example.lms.domain.Book;
import com.example.lms.repo.BookRepository;
import java.util.*;
import java.util.stream.Collectors;

public final class AuthorSearchStrategy implements SearchStrategy {
    private final BookRepository repo;
    public AuthorSearchStrategy(BookRepository repo) { this.repo = repo; }
    public List<Book> search(String q) {
        var a = q.toLowerCase(Locale.ROOT);
        return repo.findAll().stream()
                .filter(b -> b.getAuthor().toLowerCase(Locale.ROOT).contains(a))
                .collect(Collectors.toList());
    }
}
