package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.domain.model.CriterionWeight;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record RankingRequest(
        @NotEmpty List<@Valid CriterionWeightRequest> weights
) {
    public RankingWeights toRankingWeights() {
        List<CriterionWeight> criteria = weights.stream()
                .map(weight -> CriterionWeight.of(weight.criterion(), weight.weight()))
                .toList();
        return RankingWeights.from(criteria);
    }
}
