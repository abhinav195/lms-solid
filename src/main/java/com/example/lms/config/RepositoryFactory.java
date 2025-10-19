package com.example.lms.config;

import com.example.lms.repo.*;
import com.example.lms.repo.mem.*;

public final class RepositoryFactory {
    private RepositoryFactory() {}
    public static BookRepository books() { return new InMemoryBookRepository(); }
    public static PatronRepository patrons() { return new InMemoryPatronRepository(); }
    public static InventoryRepository inventory() { return new InMemoryInventoryRepository(); }
    public static LoanRepository loans() { return new InMemoryLoanRepository(); }
    public static ReservationRepository reservations() { return new InMemoryReservationRepository(); }
}