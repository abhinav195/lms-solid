package com.example.lms.domain;

import java.util.*;

public final class Reservation {
    private final UUID id;
    private final UUID bookId;
    private final UUID branchId;
    private final Deque<UUID> patronQueue = new ArrayDeque<>();

    public Reservation(UUID id, UUID bookId, UUID branchId) {
        this.id = Objects.requireNonNull(id);
        this.bookId = Objects.requireNonNull(bookId);
        this.branchId = Objects.requireNonNull(branchId);
    }

    public UUID getId() { return id; }
    public UUID getBookId() { return bookId; }
    public UUID getBranchId() { return branchId; }
    public void enqueue(UUID patronId) { patronQueue.addLast(Objects.requireNonNull(patronId)); }
    public void cancel(UUID patronId) { patronQueue.remove(Objects.requireNonNull(patronId)); }
    public UUID nextPatron() { return patronQueue.peekFirst(); }
    public UUID dequeue() { return patronQueue.pollFirst(); }
    public boolean isEmpty() { return patronQueue.isEmpty(); }
}