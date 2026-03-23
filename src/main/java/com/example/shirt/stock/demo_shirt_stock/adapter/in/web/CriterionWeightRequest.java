package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CriterionWeightRequest(
        @NotBlank String criterion,
        @NotNull @PositiveOrZero BigDecimal weight
) {
}
