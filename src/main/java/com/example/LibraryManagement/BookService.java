package com.example.LibraryManagement;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    // This method would contain the logic to add a book to the repository
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // This method would contain the logic to retrieve all books from the repository
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // This method would contain the logic to retrieve a book by its ID from the repository
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    //will delete a book by its ID from the repository
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // This method would contain the logic to update a book in the repository
    public Book updateBook(Book updatedBook) {
         return bookRepository.save(updatedBook);
//         System.out.println("Book updated: " + book);
//         return book;
    }

    public List<Book> getBooksByAuthor(String authorName) {
        return bookRepository.findAll()                         // Step 1: get all books
                .stream()                                       // Step 2: convert to stream
                .filter(book -> book.getAuthor() != null &&
                        book.getAuthor().equalsIgnoreCase(authorName))  // Step 3: filter
                .toList();                                      // Step 4: return list
    }

    public List<Book> getBooksByGenre(Genre genre) {
        return bookRepository.findAll()
                .stream()                                       // Step 2: convert to stream
                .filter(book -> book.getGenre() != null &&
                        book.getGenre().equals(genre))  // Step 3: filter
                .toList();                                      // Step 4: return list
    }

    public List<Book> getBooksByPublication(String publication) {
        return bookRepository.findAll()
                .stream()                                       // Step 2: convert to stream
                .filter(book -> book.getPublication() != null &&
                        book.getPublication().equalsIgnoreCase(publication))  // Step 3: filter
                .toList();                                      // Step 4: return list

    }

    public PublicationSummary getPublicationSummary(String publication) {

        List<Book> filteredBooks = bookRepository.findAll()
                .stream()
                .filter(book -> book.getPublication() != null &&
                        book.getPublication().equalsIgnoreCase(publication))
                .toList();

        long totalBooks = filteredBooks.size();

        long totalAvailableCopies = filteredBooks
                .stream()
                .mapToLong(Book::getAvailableCopies)
                .sum();

        return new PublicationSummary(
                publication,
                totalBooks,
                totalAvailableCopies
        );
    }
}
