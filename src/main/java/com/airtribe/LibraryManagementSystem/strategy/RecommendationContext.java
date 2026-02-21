package com.airtribe.LibraryManagementSystem.strategy;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.entity.Patron;

import java.util.List;

public class RecommendationContext {
    private RecommendationStrategy strategy;

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Book> executeStrategy(Patron patron, List<Book> allBooks, List<Patron> allPatrons) {
        return strategy.recommend(patron, allBooks, allPatrons);
    }
}