package com.example.shirt.stock.demo_shirt_stock.domain.exception;

import java.util.Set;
import java.util.stream.Collectors;

public class MissingCriterionWeightException extends RuntimeException {
    public MissingCriterionWeightException(Set<String> missing) {
        super("Missing weights for criteria: " + missing.stream().sorted().collect(Collectors.joining(", ")));
    }
}
