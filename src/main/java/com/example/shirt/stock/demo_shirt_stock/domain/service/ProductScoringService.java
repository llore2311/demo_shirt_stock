package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;

import java.util.Comparator;
import java.util.List;

public class ProductScoringService {
    private final List<RankingCriterion> criteria;

    public ProductScoringService(List<RankingCriterion> criteria) {
        if (criteria == null || criteria.isEmpty()) {
            throw new IllegalArgumentException("At least one criterion must be provided");
        }
        this.criteria = List.copyOf(criteria);
    }

    public List<RankedProduct> rank(List<Product> products, RankingWeights weights) {
        if (products == null) {
            throw new IllegalArgumentException("Products must be provided");
        }
        if (products.isEmpty()) {
            return List.of();
        }
        RankingContext context = RankingContext.fromProducts(products);
        RankingPolicy policy = RankingPolicy.of(criteria, weights);
        return products.stream()
                .map(product -> product.rankWith(policy, context))
                .sorted(scoreComparator())
                .toList();
    }

    private Comparator<RankedProduct> scoreComparator() {
        return Comparator.comparing(RankedProduct::totalScore).reversed()
                .thenComparing(ranked -> ranked.product().id().value());
    }
}
