package com.example.lms;

import com.example.lms.config.RepositoryFactory;
import com.example.lms.domain.*;
import com.example.lms.notification.NotificationService;
import com.example.lms.repo.*;
import com.example.lms.search.*;
import com.example.lms.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.Set;

public final class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        BookRepository bookRepo = RepositoryFactory.books();
        PatronRepository patronRepo = RepositoryFactory.patrons();
        InventoryRepository inventoryRepo = RepositoryFactory.inventory();
        LoanRepository loanRepo = RepositoryFactory.loans();
        ReservationRepository reservationRepo = RepositoryFactory.reservations();

        // Seed data
        var b1 = bookRepo.save(new Book("9780132350884", "Clean Code", "Robert C. Martin", Set.of("software","craft")));
        var b2 = bookRepo.save(new Book( "9780201485677", "Refactoring", "Martin Fowler", Set.of("refactoring")));
        var branchA = new LibraryBranch("Downtown");
        var branchB = new LibraryBranch("Uptown");
        var i1 = inventoryRepo.save(new InventoryItem(b1.getId(), branchA.getId(), InventoryStatus.AVAILABLE));
        var i2 = inventoryRepo.save(new InventoryItem(b1.getId(), branchA.getId(), InventoryStatus.AVAILABLE));
        var i3 = inventoryRepo.save(new InventoryItem(b2.getId(), branchB.getId(), InventoryStatus.AVAILABLE));
        var p1 = patronRepo.save(new Patron("Alice", "alice@example.com"));
        var p2 = patronRepo.save(new Patron("Bob", "bob@example.com"));

        // Services
        var lending = new LendingService(inventoryRepo, loanRepo, patronRepo);
        var branchService = new BranchService(inventoryRepo);
        var reservationSvc = new ReservationService(reservationRepo, inventoryRepo);
        reservationSvc.subscribe(new NotificationService());
        var recs = new RecommendationService(loanRepo, bookRepo);
        var search = new SearchService();

        // Search flows
        search.setStrategy(new TitleSearchStrategy(bookRepo));
        log.info("Title search 'Clean' -> {}", search.search("Clean").size());
        search.setStrategy(new AuthorSearchStrategy(bookRepo));
        log.info("Author search 'Martin' -> {}", search.search("Martin").size());
        search.setStrategy(new IsbnSearchStrategy(bookRepo));
        log.info("ISBN search '{}' -> {}", "9780132350884", search.search("9780132350884").size());

        // Checkout
        var loan1 = lending.checkout(p1.getId(), i1.getId(), LocalDate.now().plusDays(14));

        // Reservation queue and notification
        reservationSvc.reserve(p2.getId(), b1.getId(), branchA.getId());

        // Return triggers reservation observer
        lending.returnItem(i1.getId());
        reservationSvc.onItemReturned(i1.getId());

        // Branch transfer
        branchService.transferItem(i2.getId(), branchA.getId(), branchB.getId());

        // Recommendations
        var recommended = recs.recommend(p1.getId(), 5);
        log.info("Recommendations for {} -> {}", p1.getName(), recommended.stream().map(Book::getTitle).toList());
    }
}
