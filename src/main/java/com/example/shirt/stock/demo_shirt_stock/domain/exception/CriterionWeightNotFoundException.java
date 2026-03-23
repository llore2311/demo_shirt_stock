package com.example.shirt.stock.demo_shirt_stock.domain.exception;

public class CriterionWeightNotFoundException extends RuntimeException {
    public CriterionWeightNotFoundException(String criterionKey) {
        super("Missing weight for criterion: " + criterionKey);
    }
}
