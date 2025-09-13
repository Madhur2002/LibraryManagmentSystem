package service;

import model.Book;
import model.Transaction;
import model.User;
import repository.BookRepository;
import repository.TransactionRepository;
import repository.UserRepository;

import java.util.List;
import java.util.UUID;

public class TransactionService {
    private final BookRepository bookRepo;
    private final UserRepository userRepo;
    private final TransactionRepository txnRepo;

    public TransactionService(BookRepository bookRepo,
                              UserRepository userRepo,
                              TransactionRepository txnRepo) {
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
        this.txnRepo = txnRepo;
    }

    // Borrow book
    public void borrowBook(String userId, String bookId) {
        User user = userRepo.findById(userId);
        if (user == null) {
            System.out.println("Invalid user id: " + userId);
            return;
        }

        // only allow members (not librarians) to borrow
        if (user.getRole() != User.Role.MEMBER) {
            System.out.println("Only MEMBER users can borrow books.");
            return;
        }

        Book book = bookRepo.findById(bookId);
        if (book == null) {
            System.out.println("Invalid book id: " + bookId);
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available: " + book.getTitle());
            return;
        }

        // mark as borrowed
        book.setAvailable(false);
        bookRepo.save(book);

        // ✅ Always use UUID for transactionId
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                userId,
                bookId,
                "BORROW"
        );
        txnRepo.save(txn);

        System.out.println("Borrowed successfully: " + book.getTitle() + " by " + user.getName());
    }

    // Return book
    public void returnBook(String userId, String bookId) {
        User user = userRepo.findById(userId);
        if (user == null) {
            System.out.println("Invalid user id: " + userId);
            return;
        }

        Book book = bookRepo.findById(bookId);
        if (book == null) {
            System.out.println("Invalid book id: " + bookId);
            return;
        }

        // Verify that the last relevant transaction for this book was BORROW by this user
        List<Transaction> txns = txnRepo.findAll();
        boolean canReturn = false;
        for (int i = txns.size() - 1; i >= 0; i--) {
            Transaction t = txns.get(i);
            if (t.getBookId().equals(bookId)) {
                if ("BORROW".equalsIgnoreCase(t.getType()) && t.getUserId().equals(userId)) {
                    canReturn = true;
                }
                break;
            }
        }

        if (!canReturn) {
            System.out.println("This book was not borrowed by user " + userId + " (or already returned).");
            return;
        }

        // mark book available
        book.setAvailable(true);
        bookRepo.save(book);

        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                userId,
                bookId,
                "RETURN"
        );
        txnRepo.save(txn);

        System.out.println("Returned successfully: " + book.getTitle() + " by " + user.getName());
    }

    public void listTransactions() {
        List<Transaction> txns = txnRepo.findAll();
        if (txns.isEmpty()) {
            System.out.println("No transactions.");
            return;
        }
        txns.forEach(System.out::println);
    }
}
