package com.example.shirt.stock.demo_shirt_stock.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class Stock {
    private static final int SCALE = 4;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private final EnumMap<Size, Integer> quantities;

    private Stock(EnumMap<Size, Integer> quantities) {
        this.quantities = quantities;
    }

    public static Stock of(Map<Size, Integer> quantities) {
        if (quantities == null) {
            throw new IllegalArgumentException("Stock quantities must be provided");
        }
        EnumMap<Size, Integer> normalized = new EnumMap<>(Size.class);
        for (Size size : Size.values()) {
            Integer quantity = quantities.getOrDefault(size, 0);
            if (quantity == null || quantity < 0) {
                throw new IllegalArgumentException("Stock quantity must be zero or positive");
            }
            normalized.put(size, quantity);
        }
        return new Stock(normalized);
    }

    public int quantity(Size size) {
        return quantities.getOrDefault(size, 0);
    }

    public BigDecimal ratioWithStock() {
        long sizesWithStock = quantities.values().stream().filter(value -> value > 0).count();
        return BigDecimal.valueOf(sizesWithStock)
                .divide(BigDecimal.valueOf(Size.values().length), SCALE, ROUNDING);
    }

    public Map<Size, Integer> quantities() {
        return Collections.unmodifiableMap(quantities);
    }
}
