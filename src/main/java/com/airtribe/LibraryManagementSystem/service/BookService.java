package com.airtribe.LibraryManagementSystem.service;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
@Autowired
    private BookRepository bookRepository;
public Book addBook(Book book){
    return bookRepository.save(book);
}

    public Book updateBookDetailsByIsbn(String isbn, Book updatedBook) {
        Optional<Book> existingBookOpt = Optional.ofNullable(bookRepository.findByIsbn(isbn));

        if (existingBookOpt.isPresent()) {
            Book existingBook = existingBookOpt.get();
            // Update only details, not ISBN
            existingBook.setTitle(updatedBook.getTitle());
            existingBook.setAuthor(updatedBook.getAuthor());
            existingBook.setPublicationYear(updatedBook.getPublicationYear());

            return bookRepository.save(existingBook);
        } else {
            throw new RuntimeException("Book with ISBN " + isbn + " not found");
        }
    }
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    @Transactional

    public void deleteBookByIsbn(String isbn) {
        if (bookRepository.existsByIsbn(isbn)) {
            bookRepository.deleteByIsbn(isbn);
        } else {
            throw new RuntimeException("Book with ISBN " + isbn + " not found");
        }
    }
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
    public Book searchByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }


}
