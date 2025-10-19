package com.example.lms.service;

import com.example.lms.domain.Book;
import com.example.lms.domain.LoanRecord;
import com.example.lms.repo.BookRepository;
import com.example.lms.repo.LoanRepository;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class RecommendationService {
    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;

    public RecommendationService(LoanRepository loanRepo, BookRepository bookRepo) {
        this.loanRepo = loanRepo;
        this.bookRepo = bookRepo;
    }

    public List<Book> recommend(UUID patronId, int limit) {
        var loans = loanRepo.findByPatron(patronId);
        var countsByAuthor = loans.stream()
                .map(LoanRecord::getItemId) // would map item->book; simplified scoring uses overall authors
                .flatMap(x -> bookRepo.findAll().stream().map(Book::getAuthor))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return bookRepo.findAll().stream()
                .sorted((a,b) -> Long.compare(
                        countsByAuthor.getOrDefault(b.getAuthor(), 0L),
                        countsByAuthor.getOrDefault(a.getAuthor(), 0L)))
                .distinct()
                .limit(limit)
                .collect(Collectors.toList());
    }
}