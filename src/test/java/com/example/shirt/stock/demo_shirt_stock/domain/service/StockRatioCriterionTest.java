package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.ProductId;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Size;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Stock;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class StockRatioCriterionTest {

    @Test
    void scoreUsesRatioOfSizesWithStock() {
        Product product = new Product(
                new ProductId("1"),
                "Product 1",
                10,
                Stock.of(Map.of(
                        Size.S, 5,
                        Size.M, 0,
                        Size.L, 2
                ))
        );

        BigDecimal score = new StockRatioCriterion().score(product, RankingContext.fromProducts(java.util.List.of(product)));

        assertThat(score).isEqualByComparingTo(new BigDecimal("0.6667"));
    }
}
