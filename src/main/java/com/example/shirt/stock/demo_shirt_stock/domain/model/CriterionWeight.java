package com.example.shirt.stock.demo_shirt_stock.domain.model;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.InvalidWeightException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

public final class CriterionWeight {
    private static final int SCALE = 4;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private final String criterionKey;
    private final BigDecimal weight;

    private CriterionWeight(String criterionKey, BigDecimal weight) {
        this.criterionKey = criterionKey;
        this.weight = weight;
    }

    public static CriterionWeight of(String criterionKey, BigDecimal weight) {
        if (criterionKey == null || criterionKey.isBlank()) {
            throw new InvalidWeightException("Criterion key must be provided");
        }
        if (weight == null) {
            throw new InvalidWeightException("Weight must be provided");
        }
        if (weight.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidWeightException("Weight must be zero or positive");
        }
        String normalizedKey = normalizeKey(criterionKey);
        BigDecimal normalizedWeight = weight.setScale(SCALE, ROUNDING);
        return new CriterionWeight(normalizedKey, normalizedWeight);
    }

    public String criterionKey() {
        return criterionKey;
    }

    public BigDecimal weight() {
        return weight;
    }

    private static String normalizeKey(String key) {
        String trimmed = key.trim().toLowerCase(Locale.ROOT);
        StringBuilder normalized = new StringBuilder(trimmed.length());
        for (char ch : trimmed.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                normalized.append(ch);
            }
        }
        if (normalized.isEmpty()) {
            throw new InvalidWeightException("Criterion key must contain letters or digits");
        }
        return normalized.toString();
    }
}
