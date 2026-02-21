package com.airtribe.LibraryManagementSystem.controller;

import com.airtribe.LibraryManagementSystem.entity.Book;
import com.airtribe.LibraryManagementSystem.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/{patronId}")
    public List<Book> getRecommendations(@PathVariable Long patronId,
                                         @RequestParam(defaultValue = "content") String type) {
        return recommendationService.getRecommendations(patronId, type);
    }
}