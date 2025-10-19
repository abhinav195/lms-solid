package com.example.lms.repo;
import com.example.lms.domain.*;
import java.util.*;

public interface PatronRepository {
    Patron save(Patron patron);
    Optional<Patron> findById(UUID id);
    List<Patron> findAll();
}
