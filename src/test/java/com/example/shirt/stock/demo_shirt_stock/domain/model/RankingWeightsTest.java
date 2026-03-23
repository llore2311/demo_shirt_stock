package com.example.shirt.stock.demo_shirt_stock.domain.model;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.CriterionWeightNotFoundException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.DuplicateCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.InvalidWeightException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RankingWeightsTest {

    @Test
    void throwsWhenWeightsListEmpty() {
        List<CriterionWeight> weights = Collections.emptyList();

        assertThatThrownBy(() -> RankingWeights.from(weights))
                .isInstanceOf(InvalidWeightException.class);
    }

    @Test
    void throwsWhenDuplicateCriteriaProvided() {
        List<CriterionWeight> weights = List.of(
                CriterionWeight.of("sales_units", new BigDecimal("0.7")),
                CriterionWeight.of("Sales-Units", new BigDecimal("0.3"))
        );

        assertThatThrownBy(() -> RankingWeights.from(weights))
                .isInstanceOf(DuplicateCriterionWeightException.class)
                .hasMessageContaining("salesunits");
    }

    @Test
    void throwsWhenWeightForMissingCriterion() {
        RankingWeights weights = RankingWeights.from(List.of(
                CriterionWeight.of("sales_units", new BigDecimal("1.0"))
        ));

        assertThatThrownBy(() -> weights.weightFor("stockratio"))
                .isInstanceOf(CriterionWeightNotFoundException.class)
                .hasMessageContaining("stockratio");
    }
}
