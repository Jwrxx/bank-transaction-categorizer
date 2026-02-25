package com.example.transactioncategorizer.dto.summary;

import java.math.BigDecimal;

public class CategorySummaryResponse {

    private String category;
    private BigDecimal totalAmount;
    private long transactionCount;

    public CategorySummaryResponse(String category, BigDecimal totalAmount, long transactionCount) {
        this.category = category;
        this.totalAmount = totalAmount;
        this.transactionCount = transactionCount;
    }

    public String getCategory() { return category; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public long getTransactionCount() { return transactionCount; }

}
