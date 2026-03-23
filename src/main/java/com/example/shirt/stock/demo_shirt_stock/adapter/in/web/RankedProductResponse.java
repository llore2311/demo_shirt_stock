package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Size;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public record RankedProductResponse(
        String id,
        String name,
        int salesUnits,
        Map<String, Integer> stockBySize,
        BigDecimal stockRatio,
        BigDecimal totalScore,
        Map<String, BigDecimal> criteriaScores
) {
    public static RankedProductResponse from(RankedProduct ranked) {
        Map<String, Integer> stockBySize = new LinkedHashMap<>();
        for (Size size : Size.values()) {
            stockBySize.put(size.name(), ranked.product().stock().quantity(size));
        }
        return new RankedProductResponse(
                ranked.product().id().value(),
                ranked.product().name(),
                ranked.product().salesUnits(),
                stockBySize,
                ranked.product().stockRatio(),
                ranked.totalScore(),
                ranked.criteriaScores()
        );
    }
}
