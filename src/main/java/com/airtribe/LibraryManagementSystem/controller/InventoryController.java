package com.airtribe.LibraryManagementSystem.controller;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return inventoryService.getAvailableBooks();
    }

    @GetMapping("/borrowed")
    public List<Book> getBorrowedBooks() {
        return inventoryService.getBorrowedBooks();
    }
}