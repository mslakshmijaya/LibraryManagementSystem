package com.airtribe.LibraryManagementSystem.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class LendingRecord {
    @Id
    @GeneratedValue
    private Long id;


    @ManyToOne(optional = false)   // record must always have a book
    @JoinColumn(name = "book_id") // explicit FK column
    @JsonBackReference(value = "book-lendingRecords")

    private Book book;

    @ManyToOne(optional = false)   // record must always have a patron
    @JoinColumn(name = "patron_id") // explicit FK column
    @JsonBackReference(value = "patron-borrowHistory")

    private Patron patron;

    private LocalDate checkoutDate;
    private LocalDate returnDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Patron getPatron() {
        return patron;
    }

    public void setPatron(Patron patron) {
        this.patron = patron;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public void setCheckoutDate(LocalDate checkoutDate) {
        this.checkoutDate = checkoutDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
    public LendingRecord() {}

    public LendingRecord(Book book, Patron patron, LocalDate checkoutDate) {
        this.book = book;
        this.patron = patron;
        this.checkoutDate = checkoutDate;
    }

    // --- Business Logic ---
    public void markReturned() {
        this.returnDate = LocalDate.now();
        this.book.setBorrowed(false); // update book status
    }


}