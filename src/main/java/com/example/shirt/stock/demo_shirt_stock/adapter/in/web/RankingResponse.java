package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;

import java.util.List;

public record RankingResponse(
        List<RankedProductResponse> products
) {
    public static RankingResponse from(List<RankedProduct> rankedProducts) {
        List<RankedProductResponse> responses = rankedProducts.stream()
                .map(RankedProductResponse::from)
                .toList();
        return new RankingResponse(responses);
    }
}
