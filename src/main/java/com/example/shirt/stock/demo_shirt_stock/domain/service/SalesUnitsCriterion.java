package com.example.shirt.stock.demo_shirt_stock.domain.service;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SalesUnitsCriterion implements RankingCriterion {
    public static final String DEFAULT_KEY = "salesunits";
    private static final int SCALE = 4;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    @Override
    public String key() {
        return DEFAULT_KEY;
    }

    @Override
    public BigDecimal score(Product product, RankingContext context) {
        int maxSalesUnits = context.maxSalesUnits();
        if (maxSalesUnits == 0) {
            return BigDecimal.ZERO.setScale(SCALE, ROUNDING);
        }
        return BigDecimal.valueOf(product.salesUnits())
                .divide(BigDecimal.valueOf(maxSalesUnits), SCALE, ROUNDING);
    }
}
