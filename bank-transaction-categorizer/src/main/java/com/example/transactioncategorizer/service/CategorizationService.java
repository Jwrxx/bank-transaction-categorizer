package com.example.transactioncategorizer.service;

import com.example.transactioncategorizer.entity.CategoryRule;
import com.example.transactioncategorizer.repository.CategoryRuleRepository;
import com.example.transactioncategorizer.service.model.CategorizationResult;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class CategorizationService {

    public static final String UNCATEGORIZED = "UNCATEGORIZED";

    private final CategoryRuleRepository ruleRepository;

    public CategorizationService(CategoryRuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    public CategorizationResult categorize(String merchant, String description) {
        String searchable = buildSearchable(merchant, description);

        List<CategoryRule> rules = ruleRepository.findAll();

        Optional<CategoryRule> bestMatch = rules.stream()
                .filter(r -> containsIgnoreCase(searchable, r.getKeyword()))
                .max(bestRuleComparator());

        if (bestMatch.isEmpty()) {
            return new CategorizationResult(UNCATEGORIZED, 0.10);
        }

        CategoryRule rule = bestMatch.get();
        double confidence = 0.75; // keeping it simple for MVP

        return new CategorizationResult(rule.getCategory(), confidence);
    }

    private String buildSearchable(String merchant, String description) {
        String m = merchant == null ? "" : merchant;
        String d = description == null ? "" : description;
        return (m + " " + d).toLowerCase(Locale.ROOT);
    }

    private boolean containsIgnoreCase(String searchableLower, String keyword) {
        if (keyword == null) return false;
        String key = keyword.toLowerCase(Locale.ROOT).trim();
        if (key.isEmpty()) return false;
        return searchableLower.contains(key);
    }

    /**
     * Highest priority wins.
     * If tie, longest keyword wins.
     */
    private Comparator<CategoryRule> bestRuleComparator() {
        return Comparator
                .comparingInt(CategoryRule::getPriority)
                .thenComparingInt(r -> r.getKeyword() == null ? 0 : r.getKeyword().length());
    }

}
