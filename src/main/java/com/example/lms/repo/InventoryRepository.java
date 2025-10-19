package com.example.lms.repo;
import com.example.lms.domain.*;
import java.util.*;

public interface InventoryRepository {
    InventoryItem save(InventoryItem item);
    Optional<InventoryItem> findById(UUID id);
    List<InventoryItem> findByBook(UUID bookId);
    List<InventoryItem> findByBranch(UUID branchId);
    List<InventoryItem> findAll();
}
