package com.example.shirt.stock.demo_shirt_stock.domain.model;

import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingContext;
import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingCriterion;
import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingPolicy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public record Product(ProductId id, String name, int salesUnits, Stock stock) {
    private static final int SCALE = 4;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    public Product {
        if (id == null) {
            throw new IllegalArgumentException("Product id must be provided");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must be provided");
        }
        if (salesUnits < 0) {
            throw new IllegalArgumentException("Sales units must be zero or positive");
        }
        if (stock == null) {
            throw new IllegalArgumentException("Stock must be provided");
        }
    }

    public BigDecimal stockRatio() {
        return stock.ratioWithStock();
    }

    public RankedProduct rankWith(RankingPolicy policy, RankingContext context) {
        if (policy == null) {
            throw new IllegalArgumentException("Ranking policy must be provided");
        }
        if (context == null) {
            throw new IllegalArgumentException("Ranking context must be provided");
        }
        Map<String, BigDecimal> scores = new LinkedHashMap<>();
        BigDecimal totalScore = BigDecimal.ZERO;
        for (RankingCriterion criterion : policy.criteria()) {
            BigDecimal score = criterion.score(this, context);
            scores.put(criterion.key(), score);
            totalScore = totalScore.add(score.multiply(policy.weightFor(criterion.key())));
        }
        totalScore = totalScore.setScale(SCALE, ROUNDING);
        return new RankedProduct(this, totalScore, scores);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
