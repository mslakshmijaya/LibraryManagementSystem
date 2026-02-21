package com.airtribe.LibraryManagementSystem.controller;

import com.airtribe.LibraryManagementSystem.entity.LendingRecord;
import com.airtribe.LibraryManagementSystem.service.LendingRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lending")

public class LendingRecordController {

    @Autowired
    private LendingRecordService lendingService;

    @PostMapping("/checkout/{bookId}/{patronId}")
    public LendingRecord checkout(@PathVariable Long bookId, @PathVariable Long patronId) {
        return lendingService.checkoutBook(bookId, patronId);
    }

    @PostMapping("/return/{recordId}")
    public void returnBook(@PathVariable Long recordId) {
        lendingService.returnBook(recordId);
    }

    @GetMapping
    public List<LendingRecord> getAllRecords() {
        return lendingService.getAllLendingRecords();
    }

}
