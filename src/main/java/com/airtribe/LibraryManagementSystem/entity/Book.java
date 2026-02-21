package com.airtribe.LibraryManagementSystem.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id; // Primary Key
    @Column(unique = true, nullable = false)
    private String isbn;

    private String title;
    private String author;
    private int publicationYear;
    private boolean borrowed;


    public Book(String isbn, String title, String author, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.borrowed = false;
    }
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "book-lendingRecords")    // forward side
    private List<LendingRecord> lendingRecords = new ArrayList<>();

    public List<LendingRecord> getLendingRecords() {
        return lendingRecords;
    }

    public void setLendingRecords(List<LendingRecord> lendingRecords) {
        this.lendingRecords = lendingRecords;
    }

    // Constructors
    public Book() {}

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }
    // Getters & Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }



    @Override
    public String toString() {
        return "Book{" +"Id="+id+'\''+
                "ISBN='" + isbn + '\'' +
                ", Title='" + title + '\'' +
                ", Author='" + author + '\'' +
                ", PublicationYear=" + publicationYear +
                '}';
    }
}