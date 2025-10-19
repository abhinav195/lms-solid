package com.example.lms.repo;
import com.example.lms.domain.*;
import java.util.*;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findByBookAndBranch(UUID bookId, UUID branchId);
    List<Reservation> findAll();
}
