package com.example.lms.domain;

import java.util.Objects;
import java.util.UUID;

public final class LibraryBranch {
    private final UUID id;
    private final String name;

    public LibraryBranch(UUID id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
    }
    public LibraryBranch(String name){
        this(UUID.randomUUID(), name);
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
}
