package com.example.lms.domain;

import java.util.*;

public final class Patron {
    private final UUID id;
    private String name;
    private String email;
    private final List<UUID> loanHistory = new ArrayList<>();
    private final Set<String> preferences = new HashSet<>();

    public Patron(UUID id, String name, String email) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email);
    }
    public Patron(String name, String email){
        this(UUID.randomUUID(), name, email);
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<UUID> getLoanHistory() { return Collections.unmodifiableList(loanHistory); }
    public Set<String> getPreferences() { return Collections.unmodifiableSet(preferences); }
    public void rename(String name) { this.name = Objects.requireNonNull(name); }
    public void changeEmail(String email) { this.email = Objects.requireNonNull(email); }
    public void appendLoanHistory(UUID loanId) { loanHistory.add(loanId); }
    public void addPreference(String pref) { preferences.add(pref); }
}