package com.example.shirt.stock.demo_shirt_stock.domain.model;

import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingContext;
import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingPolicy;
import com.example.shirt.stock.demo_shirt_stock.domain.service.SalesUnitsCriterion;
import com.example.shirt.stock.demo_shirt_stock.domain.service.StockRatioCriterion;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class ProductRankingTest {

    @Test
    void ranksProductUsingPolicyWeights() {
        Product product = new Product(
                new ProductId("1"),
                "Product 1",
                100,
                Stock.of(Map.of(
                        Size.S, 1,
                        Size.M, 1,
                        Size.L, 1
                ))
        );

        RankingWeights weights = RankingWeights.from(List.of(
                CriterionWeight.of("sales_units", new BigDecimal("0.5")),
                CriterionWeight.of("stock_ratio", new BigDecimal("0.5"))
        ));
        RankingPolicy policy = RankingPolicy.of(List.of(
                new SalesUnitsCriterion(),
                new StockRatioCriterion()
        ), weights);
        RankingContext context = RankingContext.fromProducts(List.of(product));

        RankedProduct ranked = product.rankWith(policy, context);

        assertThat(ranked.totalScore()).isEqualByComparingTo(new BigDecimal("1.0000"));
        assertThat(ranked.criteriaScores()).containsKeys("salesunits", "stockratio");
    }
}
