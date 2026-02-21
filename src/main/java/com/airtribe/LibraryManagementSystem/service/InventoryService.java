package com.airtribe.LibraryManagementSystem.service;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private BookRepository bookRepository;

    // Get all available books
    public List<Book> getAvailableBooks() {
        return bookRepository.findByBorrowedFalse();
    }

    // Get all borrowed books
    public List<Book> getBorrowedBooks() {
        return bookRepository.findByBorrowedTrue();
    }
}