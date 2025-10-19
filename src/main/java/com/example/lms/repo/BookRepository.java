package com.example.lms.repo;
import com.example.lms.domain.*;
import java.util.*;

public interface BookRepository {
    Book save(Book book);
    Optional<Book> findById(UUID id);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findAll();
}
