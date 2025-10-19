package com.example.lms.repo.mem;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryBookRepository implements BookRepository {
    private final Map<UUID, Book> byId = new ConcurrentHashMap<>();
    private final Map<String, UUID> byIsbn = new ConcurrentHashMap<>();

    public Book save(Book book) {
        byId.put(book.getId(), book);
        byIsbn.put(book.getIsbn(), book.getId());
        return book;
    }
    public Optional<Book> findById(UUID id) { return Optional.ofNullable(byId.get(id)); }
    public Optional<Book> findByIsbn(String isbn) {
        var id = byIsbn.get(isbn);
        return id == null ? Optional.empty() : Optional.ofNullable(byId.get(id));
    }
    public List<Book> findAll() { return new ArrayList<>(byId.values()); }
}
