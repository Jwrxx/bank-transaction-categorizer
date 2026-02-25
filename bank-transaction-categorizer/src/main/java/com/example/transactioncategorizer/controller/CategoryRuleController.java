package com.example.transactioncategorizer.controller;

import com.example.transactioncategorizer.dto.rule.CategoryRuleRequest;
import com.example.transactioncategorizer.dto.rule.CategoryRuleResponse;
import com.example.transactioncategorizer.entity.CategoryRule;
import com.example.transactioncategorizer.service.CategoryRuleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rules")
public class CategoryRuleController {

    private final CategoryRuleService ruleService;

    public CategoryRuleController(CategoryRuleService ruleService) {
        this.ruleService = ruleService;
    }



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryRuleResponse create(@Valid @RequestBody CategoryRuleRequest request) {

        CategoryRule rule = new CategoryRule();
        rule.setKeyword(request.getKeyword());
        rule.setCategory(request.getCategory());
        rule.setPriority(request.getPriority() != null ? request.getPriority() : 0);

        CategoryRule saved = ruleService.create(rule);

        return new CategoryRuleResponse(
                saved.getId(),
                saved.getKeyword(),
                saved.getCategory(),
                saved.getPriority()
        );
    }

    /**
     * GET /api/rules
     */
    @GetMapping
    public List<CategoryRuleResponse> list() {
        return ruleService.listAll().stream()
                .map(r -> new CategoryRuleResponse(
                        r.getId(),
                        r.getKeyword(),
                        r.getCategory(),
                        r.getPriority()
                ))
                .toList();
    }

}
