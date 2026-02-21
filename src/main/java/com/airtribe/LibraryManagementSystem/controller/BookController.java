package com.airtribe.LibraryManagementSystem.controller;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")

public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
       return bookService.addBook(book);
    }
    @PutMapping("/{isbn}")
    public Book updateBookDetails(@PathVariable String isbn, @RequestBody Book updatedBook) {
        return bookService.updateBookDetailsByIsbn(isbn, updatedBook);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
    @DeleteMapping ("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        bookService.deleteBookByIsbn(isbn);
    }
    @GetMapping("/title/{title}")
    public List<Book> searchByTitle(@PathVariable String title) {
        return bookService.searchByTitle(title);
    }

    @GetMapping("/author/{author}")
    public List<Book> searchByAuthor(@PathVariable String author) {
        return bookService.searchByAuthor(author);
    }
    @GetMapping("/isbn/{isbn}")
    public Book searchByIsbn(@PathVariable String isbn) {
        return bookService.searchByIsbn(isbn);
    }

}
