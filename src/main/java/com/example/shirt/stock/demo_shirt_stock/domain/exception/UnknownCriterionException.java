package com.example.shirt.stock.demo_shirt_stock.domain.exception;

import java.util.Set;
import java.util.stream.Collectors;

public class UnknownCriterionException extends RuntimeException {
    public UnknownCriterionException(Set<String> unknown) {
        super("Unknown criteria received: " + unknown.stream().sorted().collect(Collectors.joining(", ")));
    }
}
