package com.example.lms.repo.mem;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryPatronRepository implements PatronRepository {
    private final Map<UUID, Patron> byId = new ConcurrentHashMap<>();
    public Patron save(Patron p) { byId.put(p.getId(), p); return p; }
    public Optional<Patron> findById(UUID id) { return Optional.ofNullable(byId.get(id)); }
    public List<Patron> findAll() { return new ArrayList<>(byId.values()); }
}
