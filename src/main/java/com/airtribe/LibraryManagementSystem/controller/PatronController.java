package com.airtribe.LibraryManagementSystem.controller;

import com.airtribe.LibraryManagementSystem.entity.LendingRecord;
import com.airtribe.LibraryManagementSystem.entity.Patron;
import com.airtribe.LibraryManagementSystem.service.LendingRecordService;
import com.airtribe.LibraryManagementSystem.service.PatronService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patrons")

public class PatronController {
    @Autowired
    private PatronService patronService;
    @Autowired
    private LendingRecordService lendingService;

    @GetMapping
    public List<Patron> findAll() {
        return patronService.findAll();
    }
    @PostMapping
    public Patron addPatron(@RequestBody Patron patron) {
        return patronService.addPatron(patron);
    }

    @PutMapping("/phone/{phone}")
    public Patron updatePatronByPhone(@PathVariable String phone, @RequestBody Patron updatedPatron) {
        return patronService.updatePatronByPhone(phone, updatedPatron);
    }

    @GetMapping("/{patronId}/history")
    public List<LendingRecord> getBorrowingHistory(@PathVariable String patronId) {
        return lendingService.getBorrowingHistory(patronId);
    }


}
