package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.MissingCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.UnknownCriterionException;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class RankingPolicy {
    private final List<RankingCriterion> criteria;
    private final RankingWeights weights;

    private RankingPolicy(List<RankingCriterion> criteria, RankingWeights weights) {
        this.criteria = criteria;
        this.weights = weights;
    }

    public static RankingPolicy of(List<RankingCriterion> criteria, RankingWeights weights) {
        if (criteria == null || criteria.isEmpty()) {
            throw new IllegalArgumentException("At least one criterion must be provided");
        }
        if (weights == null) {
            throw new IllegalArgumentException("Ranking weights must be provided");
        }
        Set<String> supported = criteria.stream().map(RankingCriterion::key).collect(Collectors.toSet());
        Set<String> provided = weights.keys();

        Set<String> missing = new HashSet<>(supported);
        missing.removeAll(provided);
        if (!missing.isEmpty()) {
            throw new MissingCriterionWeightException(missing);
        }

        Set<String> unknown = new HashSet<>(provided);
        unknown.removeAll(supported);
        if (!unknown.isEmpty()) {
            throw new UnknownCriterionException(unknown);
        }

        return new RankingPolicy(List.copyOf(criteria), weights);
    }

    public List<RankingCriterion> criteria() {
        return criteria;
    }

    public java.math.BigDecimal weightFor(String criterionKey) {
        return weights.weightFor(criterionKey);
    }
}
