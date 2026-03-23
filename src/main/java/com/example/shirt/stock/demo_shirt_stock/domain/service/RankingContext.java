package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;

import java.util.List;

public final class RankingContext {
    private final int maxSalesUnits;

    private RankingContext(int maxSalesUnits) {
        this.maxSalesUnits = maxSalesUnits;
    }

    public static RankingContext fromProducts(List<Product> products) {
        int maxSales = products.stream().mapToInt(Product::salesUnits).max().orElse(0);
        return new RankingContext(maxSales);
    }

    public int maxSalesUnits() {
        return maxSalesUnits;
    }
}
