package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.ProductId;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Size;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Stock;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class SalesUnitsCriterionTest {

    @Test
    void scoreIsNormalizedByMaxSalesUnits() {
        Product topSeller = product("1", 100, 1, 1, 1);
        Product other = product("2", 50, 1, 1, 1);

        RankingContext context = RankingContext.fromProducts(List.of(topSeller, other));
        BigDecimal score = new SalesUnitsCriterion().score(other, context);

        assertThat(score).isEqualByComparingTo(new BigDecimal("0.5000"));
    }

    private Product product(String id, int salesUnits, int small, int medium, int large) {
        return new Product(
                new ProductId(id),
                "Product " + id,
                salesUnits,
                Stock.of(Map.of(
                        Size.S, small,
                        Size.M, medium,
                        Size.L, large
                ))
        );
    }
}
