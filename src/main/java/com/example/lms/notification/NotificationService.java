package com.example.lms.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.UUID;

public final class NotificationService implements ReservationObserver {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);
    public void onAvailable(UUID bookId, UUID patronId, UUID branchId) {
        log.info("Notify patron {}: Book {} is available at branch {}", patronId, bookId, branchId);
    }
}