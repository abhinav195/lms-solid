package com.example.lms.service;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.*;

public final class LendingService {
    private static final Logger log = LoggerFactory.getLogger(LendingService.class);
    private final InventoryRepository inventoryRepo;
    private final LoanRepository loanRepo;
    private final PatronRepository patronRepo;

    public LendingService(InventoryRepository inventoryRepo, LoanRepository loanRepo, PatronRepository patronRepo) {
        this.inventoryRepo = inventoryRepo;
        this.loanRepo = loanRepo;
        this.patronRepo = patronRepo;
    }

    public synchronized LoanRecord checkout(UUID patronId, UUID itemId, LocalDate dueDate) {
        var item = inventoryRepo.findById(itemId).orElseThrow(() -> new IllegalArgumentException("Item not found"));
        if (item.getStatus() != InventoryStatus.AVAILABLE) throw new IllegalStateException("Item not available");
        loanRepo.findOpenByItem(itemId).ifPresent(l -> { throw new IllegalStateException("Item already loaned"); });
        var loan = new LoanRecord(UUID.randomUUID(), itemId, patronId, LocalDate.now(), dueDate);
        item.setStatus(InventoryStatus.CHECKED_OUT);
        inventoryRepo.save(item);
        loanRepo.save(loan);
        patronRepo.findById(patronId).ifPresent(p -> p.appendLoanHistory(loan.getId()));
        log.info("Checkout item {} to patron {} due {}", itemId, patronId, dueDate);
        return loan;
    }

    public synchronized void returnItem(UUID itemId) {
        var item = inventoryRepo.findById(itemId).orElseThrow(() -> new IllegalArgumentException("Item not found"));
        var loan = loanRepo.findOpenByItem(itemId).orElseThrow(() -> new IllegalStateException("No open loan"));
        loan.markReturned(LocalDate.now());
        loanRepo.save(loan);
        item.setStatus(InventoryStatus.AVAILABLE);
        inventoryRepo.save(item);
        log.info("Return item {} (loan {})", itemId, loan.getId());
    }
}