package com.example.lms.repo.mem;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryReservationRepository implements ReservationRepository {
    private final Map<String, Reservation> byKey = new ConcurrentHashMap<>();
    private String key(UUID book, UUID branch) { return book + "::" + branch; }
    public Reservation save(Reservation r) { byKey.put(key(r.getBookId(), r.getBranchId()), r); return r; }
    public Optional<Reservation> findByBookAndBranch(UUID bookId, UUID branchId) {
        return Optional.ofNullable(byKey.get(key(bookId, branchId)));
    }
    public List<Reservation> findAll() { return new ArrayList<>(byKey.values()); }
}
