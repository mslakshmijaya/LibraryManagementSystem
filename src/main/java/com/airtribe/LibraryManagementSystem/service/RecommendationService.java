package com.airtribe.LibraryManagementSystem.service;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.entity.Patron;
import com.airtribe.LibraryManagementSystem.repository.BookRepository;
import com.airtribe.LibraryManagementSystem.repository.PatronRepository;
import com.airtribe.LibraryManagementSystem.strategy.ContentBasedStrategy;
import com.airtribe.LibraryManagementSystem.strategy.RecommendationContext;
import com.airtribe.LibraryManagementSystem.strategy.RecommendationStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PatronRepository patronRepository;

    private final RecommendationContext context = new RecommendationContext();

    public List<Book> getRecommendations(Long patronId, String type) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));

        List<Book> allBooks = bookRepository.findAll();
        List<Patron> allPatrons = patronRepository.findAll();

        RecommendationStrategy strategy;

        if ("content".equalsIgnoreCase(type)) {
            strategy = new ContentBasedStrategy();
        } else {
            throw new IllegalArgumentException("Unknown recommendation type: " + type);
        }

        context.setStrategy(strategy);
        return context.executeStrategy(patron, allBooks, allPatrons);
    }


}
