package com.example.transactioncategorizer.service;

import com.example.transactioncategorizer.entity.CategoryRule;
import com.example.transactioncategorizer.repository.CategoryRuleRepository;
import com.example.transactioncategorizer.service.model.CategorizationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CategorizationServiceTest {

    private CategoryRuleRepository ruleRepository;
    private CategorizationService categorizationService;

    @BeforeEach
    void setUp() {
        ruleRepository = mock(CategoryRuleRepository.class);
        categorizationService = new CategorizationService(ruleRepository);
    }

    @Test
    void picksHighestPriorityRule() {
        CategoryRule low = rule("net", "INTERNET", 1);
        CategoryRule high = rule("netflix", "ENTERTAINMENT", 10);

        when(ruleRepository.findAll()).thenReturn(List.of(low, high));

        CategorizationResult result =
                categorizationService.categorize("Netflix", "Netflix monthly charge");

        assertEquals("ENTERTAINMENT", result.getCategory());
    }

    @Test
    void returnsUNCATEGORIZEDWhenNoMatch() {
        when(ruleRepository.findAll()).thenReturn(List.of());

        CategorizationResult result =
                categorizationService.categorize("Random", "Random transaction");

        assertEquals("UNCATEGORIZED", result.getCategory());
        assertEquals(0.10, result.getConfidence(), 0.0001);
    }

    private CategoryRule rule(String keyword, String category, int priority) {
        CategoryRule r = new CategoryRule();
        r.setKeyword(keyword);
        r.setCategory(category);
        r.setPriority(priority);
        return r;
    }

}
