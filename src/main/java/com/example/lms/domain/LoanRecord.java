package com.example.lms.domain;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public final class LoanRecord {
    private final UUID id;
    private final UUID itemId;
    private final UUID patronId;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public LoanRecord(UUID id, UUID itemId, UUID patronId, LocalDate checkoutDate, LocalDate dueDate) {
        this.id = Objects.requireNonNull(id);
        this.itemId = Objects.requireNonNull(itemId);
        this.patronId = Objects.requireNonNull(patronId);
        this.checkoutDate = Objects.requireNonNull(checkoutDate);
        this.dueDate = Objects.requireNonNull(dueDate);
    }
    public LoanRecord(UUID itemId, UUID patronId, LocalDate checkoutDate, LocalDate dueDate){
        this(UUID.randomUUID(), itemId, patronId, checkoutDate, dueDate);
    }

    public UUID getId() { return id; }
    public UUID getItemId() { return itemId; }
    public UUID getPatronId() { return patronId; }
    public LocalDate getCheckoutDate() { return checkoutDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void markReturned(LocalDate date) { this.returnDate = Objects.requireNonNull(date); }
    public boolean isOpen() { return returnDate == null; }
}