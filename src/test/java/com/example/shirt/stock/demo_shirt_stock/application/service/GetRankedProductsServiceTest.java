package com.example.shirt.stock.demo_shirt_stock.application.service;

import com.example.shirt.stock.demo_shirt_stock.domain.exception.MissingCriterionWeightException;
import com.example.shirt.stock.demo_shirt_stock.domain.exception.UnknownCriterionException;
import com.example.shirt.stock.demo_shirt_stock.application.port.out.ProductRepository;
import com.example.shirt.stock.demo_shirt_stock.domain.model.CriterionWeight;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.ProductId;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Size;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Stock;
import com.example.shirt.stock.demo_shirt_stock.domain.service.ProductScoringService;
import com.example.shirt.stock.demo_shirt_stock.domain.service.SalesUnitsCriterion;
import com.example.shirt.stock.demo_shirt_stock.domain.service.StockRatioCriterion;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GetRankedProductsServiceTest {

    @Test
    void returnsProductsOrderedByWeightedScore() {
        Product high = product("A", 100, 5, 5, 5);
        Product low = product("B", 20, 5, 0, 0);

        ProductRepository repository = () -> List.of(high, low);
        ProductScoringService scoringService = new ProductScoringService(List.of(
                new SalesUnitsCriterion(),
                new StockRatioCriterion()
        ));
        GetRankedProductsService service = new GetRankedProductsService(repository, scoringService);

        RankingWeights weights = RankingWeights.from(List.of(
                CriterionWeight.of("sales_units", new BigDecimal("0.7")),
                CriterionWeight.of("stock_ratio", new BigDecimal("0.3"))
        ));

        List<RankedProduct> ranked = service.getRankedProducts(weights);

        assertThat(ranked).hasSize(2);
        assertThat(ranked.getFirst().product().id().value()).isEqualTo("A");
    }

    @Test
    void throwsWhenMissingCriterionWeight() {
        Product product = product("A", 100, 5, 5, 5);

        ProductRepository repository = () -> List.of(product);
        ProductScoringService scoringService = new ProductScoringService(List.of(
                new SalesUnitsCriterion(),
                new StockRatioCriterion()
        ));
        GetRankedProductsService service = new GetRankedProductsService(repository, scoringService);

        RankingWeights weights = RankingWeights.from(List.of(
                CriterionWeight.of("sales_units", new BigDecimal("1.0"))
        ));

        assertThatThrownBy(() -> service.getRankedProducts(weights))
                .isInstanceOf(MissingCriterionWeightException.class)
                .hasMessageContaining("stockratio");
    }

    @Test
    void throwsWhenUnknownCriterionWeight() {
        Product product = product("A", 100, 5, 5, 5);

        ProductRepository repository = () -> List.of(product);
        ProductScoringService scoringService = new ProductScoringService(List.of(
                new SalesUnitsCriterion(),
                new StockRatioCriterion()
        ));
        GetRankedProductsService service = new GetRankedProductsService(repository, scoringService);

        RankingWeights weights = RankingWeights.from(List.of(
                CriterionWeight.of("sales_units", new BigDecimal("0.7")),
                CriterionWeight.of("stock_ratio", new BigDecimal("0.2")),
                CriterionWeight.of("unknown_criterion", new BigDecimal("0.1"))
        ));

        assertThatThrownBy(() -> service.getRankedProducts(weights))
                .isInstanceOf(UnknownCriterionException.class)
                .hasMessageContaining("unknowncriterion");
    }

    private Product product(String id, int salesUnits, int small, int medium, int large) {
        return new Product(
                new ProductId(id),
                "Product " + id,
                salesUnits,
                Stock.of(Map.of(
                        Size.S, small,
                        Size.M, medium,
                        Size.L, large
                ))
        );
    }
}
