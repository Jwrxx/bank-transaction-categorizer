package com.example.transactioncategorizer.service.model;

public class CategorizationResult {

    private final String category;
    private final double confidence;

    public CategorizationResult(String category, double confidence) {
        this.category = category;
        this.confidence = confidence;
    }

    public String getCategory() {
        return category;
    }

    public double getConfidence() {
        return confidence;
    }

}
