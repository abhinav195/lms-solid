package com.example.lms.repo.mem;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public final class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<UUID, InventoryItem> byId = new ConcurrentHashMap<>();
    public InventoryItem save(InventoryItem item) { byId.put(item.getId(), item); return item; }
    public Optional<InventoryItem> findById(UUID id) { return Optional.ofNullable(byId.get(id)); }
    public List<InventoryItem> findByBook(UUID bookId) {
        return byId.values().stream().filter(i -> i.getBookId().equals(bookId)).collect(Collectors.toList());
    }
    public List<InventoryItem> findByBranch(UUID branchId) {
        return byId.values().stream().filter(i -> i.getBranchId().equals(branchId)).collect(Collectors.toList());
    }
    public List<InventoryItem> findAll() { return new ArrayList<>(byId.values()); }
}
