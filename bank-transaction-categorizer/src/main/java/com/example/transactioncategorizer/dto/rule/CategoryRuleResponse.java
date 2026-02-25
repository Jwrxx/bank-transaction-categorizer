package com.example.transactioncategorizer.dto.rule;

public class CategoryRuleResponse {

    private Long id;
    private String keyword;
    private String category;
    private int priority;

    public CategoryRuleResponse(Long id, String keyword, String category, int priority) {
        this.id = id;
        this.keyword = keyword;
        this.category = category;
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public String getKeyword() {
        return keyword;
    }

    public String getCategory() {
        return category;
    }

    public int getPriority() {
        return priority;
    }

}
