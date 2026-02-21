package com.example.LibraryManagement;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        // Logic to add a book would go here
        Book savedbook = bookService.addBook(book);
        return ResponseEntity.ok(savedbook);
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        // Logic to retrieve a book by ID would go here
        Book book = bookService.getBookById(id);
        if (book != null) {
            return ResponseEntity.ok(book);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {

        Book existingBook = bookService.getBookById(id);
        if (existingBook != null) {
            updatedBook.setId(id); // Ensure the ID is set for the update
            Book book = bookService.updateBook(updatedBook); // Reuse addBook for simplicity
            return ResponseEntity.ok( book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {

        Book existingBook = bookService.getBookById(id);
        if (existingBook != null) {
            bookService.deleteBook(id); // You would need to implement this method in BookService
            return ResponseEntity.ok("Book deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/books/author/{authorName}")
    public ResponseEntity<List<Book>> getBooksByAuthor(@PathVariable String authorName) {

        List<Book> books = bookService.getBooksByAuthor(authorName);

        if (books.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(books);
    }

    @GetMapping("/books/genre/{genre}")
    public ResponseEntity<List<Book>> getBooksByGenre(@PathVariable Genre genre) {
        List<Book> books = bookService.getBooksByGenre(genre);

        if (books.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(books);
    }

    @GetMapping("/books/publication/{publication}")
    public ResponseEntity<List<Book>> getBooksByPublication(@PathVariable String publication) {
        List<Book> books = bookService.getBooksByPublication(publication);

        if (books.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(books);
    }

    @GetMapping("/books/publication/{publication}/summary")
    public ResponseEntity<PublicationSummary> getPublicationSummary(@PathVariable String publication) {

        PublicationSummary summary = bookService.getPublicationSummary(publication);

        if (summary.getTotalBooks() == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(summary);
    }

}
