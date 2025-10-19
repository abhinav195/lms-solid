package com.example.lms.repo.mem;

import com.example.lms.domain.*;
import com.example.lms.repo.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public final class InMemoryLoanRepository implements LoanRepository {
    private final Map<UUID, LoanRecord> byId = new ConcurrentHashMap<>();
    private final Map<UUID, UUID> openByItem = new ConcurrentHashMap<>();

    public LoanRecord save(LoanRecord loan) {
        byId.put(loan.getId(), loan);
        if (loan.isOpen()) openByItem.put(loan.getItemId(), loan.getId());
        else openByItem.remove(loan.getItemId());
        return loan;
    }
    public Optional<LoanRecord> findById(UUID id) { return Optional.ofNullable(byId.get(id)); }
    public Optional<LoanRecord> findOpenByItem(UUID itemId) {
        var id = openByItem.get(itemId);
        return id == null ? Optional.empty() : Optional.ofNullable(byId.get(id));
    }
    public List<LoanRecord> findByPatron(UUID patronId) {
        return byId.values().stream().filter(l -> l.getPatronId().equals(patronId)).collect(Collectors.toList());
    }
    public List<LoanRecord> findAll() { return new ArrayList<>(byId.values()); }
}
