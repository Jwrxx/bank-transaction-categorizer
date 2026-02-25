package com.example.transactioncategorizer.service;

import com.example.transactioncategorizer.entity.CategoryRule;
import com.example.transactioncategorizer.repository.CategoryRuleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryRuleService {

    private final CategoryRuleRepository ruleRepository;

    public CategoryRuleService(CategoryRuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    public CategoryRule create(CategoryRule rule) {
        // Keep it minimal: validation is handled by Bean Validation annotations.
        return ruleRepository.save(rule);
    }

    public List<CategoryRule> listAll() {
        // Default ordering:
        // The highest priority first, then keyword alphabetically
        Sort sort = Sort.by(Sort.Order.desc("priority"), Sort.Order.asc("keyword"));
        return ruleRepository.findAll(sort);
    }


}
