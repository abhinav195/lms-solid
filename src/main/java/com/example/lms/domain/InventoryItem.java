package com.example.lms.domain;

import java.util.Objects;
import java.util.UUID;

public final class InventoryItem {
    private final UUID id;
    private final UUID bookId;
    private UUID branchId;
    private InventoryStatus status;

    public InventoryItem(UUID id, UUID bookId, UUID branchId, InventoryStatus status) {
        this.id = Objects.requireNonNull(id);
        this.bookId = Objects.requireNonNull(bookId);
        this.branchId = Objects.requireNonNull(branchId);
        this.status = Objects.requireNonNull(status);
    }
    public InventoryItem(UUID bookId, UUID branchId, InventoryStatus status){
        this(UUID.randomUUID(), bookId, branchId, status);
    }

    public UUID getId() { return id; }
    public UUID getBookId() { return bookId; }
    public UUID getBranchId() { return branchId; }
    public InventoryStatus getStatus() { return status; }
    public void setBranchId(UUID newBranch) { this.branchId = Objects.requireNonNull(newBranch); }
    public void setStatus(InventoryStatus status) { this.status = Objects.requireNonNull(status); }
}
