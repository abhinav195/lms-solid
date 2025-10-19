package com.example.lms.repo;
import com.example.lms.domain.*;
import java.util.*;

public interface LoanRepository {
    LoanRecord save(LoanRecord loan);
    Optional<LoanRecord> findById(UUID id);
    Optional<LoanRecord> findOpenByItem(UUID itemId);
    List<LoanRecord> findByPatron(UUID patronId);
    List<LoanRecord> findAll();
}

