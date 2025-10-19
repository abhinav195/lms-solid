package com.example.lms.notification;

import java.util.UUID;

public interface ReservationObserver {
    void onAvailable(UUID bookId, UUID patronId, UUID branchId);
}