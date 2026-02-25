package com.example.transactioncategorizer.dto.transaction;

import java.math.BigDecimal;
import java.time.LocalDate;


public class TransactionResponse {

    private Long id;
    private String merchant;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private String category;
    private Double confidence;

    public TransactionResponse(Long id, String merchant, String description,
                               BigDecimal amount, LocalDate date,
                               String category, Double confidence) {
        this.id = id;
        this.merchant = merchant;
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.confidence = confidence;
    }

    public Long getId() { return id; }
    public String getMerchant() { return merchant; }
    public String getDescription() { return description; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getCategory() { return category; }
    public Double getConfidence() { return confidence; }

}
