package com.example.lms.service;

import com.example.lms.domain.InventoryStatus;
import com.example.lms.repo.InventoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public final class BranchService {
    private static final Logger log = LoggerFactory.getLogger(BranchService.class);
    private final InventoryRepository inventoryRepo;

    public BranchService(InventoryRepository inventoryRepo) {
        this.inventoryRepo = inventoryRepo;
    }

    public synchronized void transferItem(UUID itemId, UUID from, UUID to) {
        var item = inventoryRepo.findById(itemId).orElseThrow(() -> new IllegalArgumentException("Item not found"));
        if (!item.getBranchId().equals(from)) throw new IllegalStateException("Item not at source branch");
        if (item.getStatus() != InventoryStatus.AVAILABLE) throw new IllegalStateException("Item not transferable");
        item.setStatus(InventoryStatus.IN_TRANSFER);
        inventoryRepo.save(item);
        log.info("Transfer started for item {} from {} to {}", itemId, from, to);
        item.setBranchId(to);
        item.setStatus(InventoryStatus.AVAILABLE);
        inventoryRepo.save(item);
        log.info("Transfer completed for item {} now at {}", itemId, to);
    }
}