package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;

import java.math.BigDecimal;

public interface RankingCriterion {
    String key();

    BigDecimal score(Product product, RankingContext context);
}
