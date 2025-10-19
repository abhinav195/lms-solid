package com.example.lms.search;

import com.example.lms.domain.Book;
import com.example.lms.repo.BookRepository;
import java.util.*;
import java.util.stream.Collectors;

public final class TitleSearchStrategy implements SearchStrategy {
    private final BookRepository repo;
    public TitleSearchStrategy(BookRepository repo) { this.repo = repo; }
    public List<Book> search(String q) {
        var t = q.toLowerCase(Locale.ROOT);
        return repo.findAll().stream()
                .filter(b -> b.getTitle().toLowerCase(Locale.ROOT).contains(t))
                .collect(Collectors.toList());
    }
}
