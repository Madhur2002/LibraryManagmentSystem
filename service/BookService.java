package service;

import model.Book;
import model.User;
import repository.BookRepository;

import java.util.List;

public class BookService {
    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void addBook(User user, String id, String title, String author) {
        if (user.getRole() != User.Role.LIBRARIAN) {
            System.out.println("Only Librarians can add books.");
            return;
        }
        bookRepo.save(new Book(id, title, author));
        System.out.println("Book added.");
    }

    public void removeBook(User user, String id) {
        if (user.getRole() != User.Role.LIBRARIAN) {
            System.out.println("Only Librarians can remove books.");
            return;
        }
        if (bookRepo.findById(id) != null) {
            bookRepo.delete(id);
            System.out.println("Book removed.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void listBooks() {
        for (Book b : bookRepo.findAll()) {
            System.out.println(b);
        }
    }

    public void searchByTitle(String title) {
        List<Book> found = bookRepo.findByTitle(title);
        if (found.isEmpty()) System.out.println("No books found.");
        else found.forEach(System.out::println);
    }
}
