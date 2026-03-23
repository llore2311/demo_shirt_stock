package com.example.shirt.stock.demo_shirt_stock.domain.model;

import java.util.Locale;

public enum Size {
    S,
    M,
    L;

    public static Size fromKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("Size key must be provided");
        }
        return Size.valueOf(key.trim().toUpperCase(Locale.ROOT));
    }
}
