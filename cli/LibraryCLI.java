package cli;

import service.*;
import repository.*;
import model.*;

import java.util.Scanner;
import java.util.UUID;

public class LibraryCLI {
    private final Scanner sc = new Scanner(System.in);
    private final BookService bookService;
    private final UserService userService;
    private final TransactionService txnService;

    public LibraryCLI() {
        BookRepository bookRepo = new BookRepository();
        UserRepository userRepo = new UserRepository();
        TransactionRepository txnRepo = new TransactionRepository();

        this.bookService = new BookService(bookRepo);
        this.userService = new UserService(userRepo);
        this.txnService = new TransactionService(bookRepo, userRepo, txnRepo);
    }

    public void start() {
        System.out.println("Welcome to LMS (CLI).");
        boolean running = true;
        while (running) {
            printMenu();
            String c = sc.nextLine().trim();
            switch (c) {
                case "1": addBookFlow(); break;
                case "2": removeBookFlow(); break;
                case "3": bookService.listBooks(); break;
                case "4": searchByTitle(); break;
                case "5": createUserFlow(); break;
                case "6": borrowFlow(); break;
                case "7": returnFlow(); break;
                case "8": txnService.listTransactions(); break;
                case "9": userService.listUsers(); break;
                case "10": running = false; break;
                default: System.out.println("Invalid option"); break;
            }
        }
        System.out.println("Done");
    }

    private void printMenu() {
        System.out.println("\nChoose option:");
        System.out.println("1. Add Book (Librarian)");
        System.out.println("2. Remove Book (Librarian)");
        System.out.println("3. List All Books");
        System.out.println("4. Search Books by Title");
        System.out.println("5. Create User");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. List Transactions");
        System.out.println("9. List Users");
        System.out.println("10. Exit");
        System.out.print("> ");
    }

    private void addBookFlow() {
        System.out.print("Enter your user id (must be librarian): ");
        String uid = sc.nextLine();
        User user = userService.findUser(uid);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        System.out.print("Enter book id: ");
        String id = sc.nextLine();
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        bookService.addBook(user, id, title, author);
    }

    private void removeBookFlow() {
        System.out.print("Enter your user id (must be librarian): ");
        String uid = sc.nextLine();
        User user = userService.findUser(uid);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        System.out.print("Enter book id to remove: ");
        String bid = sc.nextLine();
        bookService.removeBook(user, bid);
    }

    private void searchByTitle() {
        System.out.print("Enter title keyword: ");
        bookService.searchByTitle(sc.nextLine());
    }

    private void createUserFlow() {
        System.out.print("Enter user id: ");
        String id = sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter role (LIBRARIAN / MEMBER): ");
        String roleStr = sc.nextLine().toUpperCase();
        User.Role role = roleStr.equals("LIBRARIAN") ? User.Role.LIBRARIAN : User.Role.MEMBER;
        userService.addUser(id, name, role);
    }

    private void borrowFlow() {
        System.out.print("Enter user id: ");
        String uid = sc.nextLine();
        System.out.print("Enter book id: ");
        String bid = sc.nextLine();
        txnService.borrowBook(uid, bid);
    }

    private void returnFlow() {
        System.out.print("Enter user id: ");
        String uid = sc.nextLine();
        System.out.print("Enter book id: ");
        String bid = sc.nextLine();
        txnService.returnBook(uid, bid);
    }
}
