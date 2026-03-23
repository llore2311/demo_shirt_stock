package com.example.shirt.stock.demo_shirt_stock.domain.exception;

import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateCriterionWeightException extends RuntimeException {
    public DuplicateCriterionWeightException(Set<String> duplicates) {
        super("Duplicate criterion weights provided: " + duplicates.stream().sorted().collect(Collectors.joining(", ")));
    }
}
