package com.example.lms.service;

import com.example.lms.domain.Book;
import com.example.lms.search.SearchStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public final class SearchService {
    private static final Logger log = LoggerFactory.getLogger(SearchService.class);
    private SearchStrategy strategy;

    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }
    public List<Book> search(String query) {
        var results = strategy.search(query);
        log.info("Search '{}' -> {} results via {}", query, results.size(), strategy.getClass().getSimpleName());
        return results;
    }
}