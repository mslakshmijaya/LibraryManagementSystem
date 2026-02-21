package com.airtribe.LibraryManagementSystem.strategy;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.entity.Patron;

import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(Patron patron, List<Book> allBooks, List<Patron> allPatrons);


}