package com.example.lms.service;

import com.example.lms.domain.*;
import com.example.lms.notification.ReservationObserver;
import com.example.lms.repo.InventoryRepository;
import com.example.lms.repo.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public final class ReservationService {
    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);
    private final ReservationRepository reservationRepo;
    private final InventoryRepository inventoryRepo;
    private final List<ReservationObserver> observers = new ArrayList<>();

    public ReservationService(ReservationRepository reservationRepo, InventoryRepository inventoryRepo) {
        this.reservationRepo = reservationRepo;
        this.inventoryRepo = inventoryRepo;
    }

    public void subscribe(ReservationObserver obs) { observers.add(obs); }
    public void unsubscribe(ReservationObserver obs) { observers.remove(obs); }

    public synchronized void reserve(UUID patronId, UUID bookId, UUID branchId) {
        var res = reservationRepo.findByBookAndBranch(bookId, branchId)
                .orElseGet(() -> reservationRepo.save(new Reservation(UUID.randomUUID(), bookId, branchId)));
        res.enqueue(patronId);
        reservationRepo.save(res);
        log.info("Reservation queued: patron {} for book {} at {}", patronId, bookId, branchId);
    }

    public synchronized void cancel(UUID patronId, UUID bookId, UUID branchId) {
        reservationRepo.findByBookAndBranch(bookId, branchId).ifPresent(r -> {
            r.cancel(patronId);
            reservationRepo.save(r);
            log.info("Reservation canceled: patron {} for book {} at {}", patronId, bookId, branchId);
        });
    }

    public synchronized void onItemReturned(UUID itemId) {
        inventoryRepo.findById(itemId).ifPresent(item -> {
            reservationRepo.findByBookAndBranch(item.getBookId(), item.getBranchId()).ifPresent(res -> {
                if (!res.isEmpty()) {
                    var patronId = res.dequeue();
                    reservationRepo.save(res);
                    observers.forEach(o -> o.onAvailable(item.getBookId(), patronId, item.getBranchId()));
                    log.info("Reservation advanced: next patron {} for book {}", patronId, item.getBookId());
                }
            });
        });
    }
}