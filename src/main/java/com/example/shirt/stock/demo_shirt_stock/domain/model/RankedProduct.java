package com.example.shirt.stock.demo_shirt_stock.domain.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Map;

public record RankedProduct(Product product, BigDecimal totalScore, Map<String, BigDecimal> criteriaScores) {

    public RankedProduct(Product product, BigDecimal totalScore, Map<String, BigDecimal> criteriaScores) {
        if (product == null) {
            throw new IllegalArgumentException("Product must be provided");
        }
        if (totalScore == null) {
            throw new IllegalArgumentException("Total score must be provided");
        }
        if (criteriaScores == null) {
            throw new IllegalArgumentException("Criteria scores must be provided");
        }
        this.product = product;
        this.totalScore = totalScore;
        this.criteriaScores = Collections.unmodifiableMap(criteriaScores);
    }
}
