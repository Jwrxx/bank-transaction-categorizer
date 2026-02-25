package com.example.transactioncategorizer.dto.rule;

import jakarta.validation.constraints.NotBlank;

public class CategoryRuleRequest {

    @NotBlank
    private String keyword;

    @NotBlank
    private String category;

    private Integer priority;

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
