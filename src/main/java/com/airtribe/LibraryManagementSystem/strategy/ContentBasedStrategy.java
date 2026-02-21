package com.airtribe.LibraryManagementSystem.strategy;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.entity.LendingRecord;
import com.airtribe.LibraryManagementSystem.entity.Patron;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ContentBasedStrategy implements RecommendationStrategy {
    @Override
    public List<Book> recommend(Patron patron, List<Book> allBooks, List<Patron> allPatrons) {
        Set<String> favoriteAuthors = patron.getBorrowHistory()
                .stream()
                .map(r -> r.getBook().getAuthor())
                .collect(Collectors.toSet());

        return allBooks.stream()
                .filter(book -> favoriteAuthors.contains(book.getAuthor()))
                .filter(book -> patron.getBorrowHistory()
                        .stream()
                        .map(LendingRecord::getBook)
                        .noneMatch(b -> b.equals(book)))
                .toList();
    }
}