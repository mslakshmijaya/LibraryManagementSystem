package com.airtribe.LibraryManagementSystem.service;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.entity.LendingRecord;
import com.airtribe.LibraryManagementSystem.entity.Patron;
import com.airtribe.LibraryManagementSystem.exception.BookNotFoundException;
import com.airtribe.LibraryManagementSystem.exception.PatronNotFoundException;
import com.airtribe.LibraryManagementSystem.repository.BookRepository;
import com.airtribe.LibraryManagementSystem.repository.LendingRecordRepository;
import com.airtribe.LibraryManagementSystem.repository.PatronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LendingRecordService {
    @Autowired
    private LendingRecordRepository lendingRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PatronRepository patronRepository;

    // Checkout a book
    public LendingRecord checkoutBook(Long bookId, Long patronId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book with id " + bookId + " not found"));

        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new PatronNotFoundException("Patron with id " + patronId + " not found"));

        if (book.isBorrowed()) {
            throw new IllegalStateException("Book is already borrowed");
        }

        book.setBorrowed(true);
        bookRepository.save(book);

        LendingRecord record = new LendingRecord(book, patron, LocalDate.now());
        return lendingRecordRepository.save(record);
    }

    // Return a book
    public LendingRecord returnBook(Long recordId) {
        LendingRecord record = lendingRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Lending record not found"));

        record.markReturned();
        lendingRecordRepository.save(record);

        return record;
    }
    // Get all lending records
    public List<LendingRecord> getAllLendingRecords() {
        return lendingRecordRepository.findAll();
    }
    public List<LendingRecord> getBorrowingHistory(String patronId) {
        return lendingRecordRepository.findByPatronId(patronId);
    }

}
