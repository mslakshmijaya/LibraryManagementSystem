package com.airtribe.LibraryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.airtribe.LibraryManagementSystem.entity.Book;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    // Search by ISBN (exact match)
    Book findByIsbn(String isbn);

    // Custom delete method using ISBN
    void deleteByIsbn(String isbn);

    // Optional: check existence by ISBN
    boolean existsByIsbn(String isbn);
    // Search by title (case-insensitive, partial match)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search by author (case-insensitive, partial match)
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByBorrowedFalse();
    List<Book> findByBorrowedTrue();

}
