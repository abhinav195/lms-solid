package com.example.lms.search;

import com.example.lms.domain.Book;
import java.util.*;

public interface SearchStrategy {
    List<Book> search(String query);
}