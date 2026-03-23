package com.example.shirt.stock.demo_shirt_stock.domain.model;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.CriterionWeightNotFoundException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.DuplicateCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.InvalidWeightException;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class RankingWeights {
    private final Map<String, BigDecimal> weights;

    private RankingWeights(Map<String, BigDecimal> weights) {
        this.weights = weights;
    }

    public static RankingWeights from(List<CriterionWeight> weights) {
        if (weights == null || weights.isEmpty()) {
            throw new InvalidWeightException("At least one criterion weight must be provided");
        }
        Map<String, BigDecimal> normalized = new LinkedHashMap<>();
        Set<String> duplicates = new HashSet<>();
        for (CriterionWeight weight : weights) {
            if (weight == null) {
                throw new InvalidWeightException("Criterion weight must be provided");
            }
            String key = weight.criterionKey();
            if (normalized.containsKey(key)) {
                duplicates.add(key);
            }
            normalized.put(key, weight.weight());
        }
        if (!duplicates.isEmpty()) {
            throw new DuplicateCriterionWeightException(duplicates);
        }
        return new RankingWeights(Collections.unmodifiableMap(normalized));
    }

    public BigDecimal weightFor(String criterionKey) {
        BigDecimal weight = weights.get(criterionKey);
        if (weight == null) {
            throw new CriterionWeightNotFoundException(criterionKey);
        }
        return weight;
    }

    public Set<String> keys() {
        return weights.keySet();
    }

    public Map<String, BigDecimal> asMap() {
        return weights;
    }
}

