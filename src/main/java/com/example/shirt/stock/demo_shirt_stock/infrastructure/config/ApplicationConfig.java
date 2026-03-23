package com.example.shirt.stock.demo_shirt_stock.infrastructure.config;

import com.example.shirt.stock.demo_shirt_stock.application.port.in.GetRankedProductsUseCase;
import com.example.shirt.stock.demo_shirt_stock.application.port.out.ProductRepository;
import com.example.shirt.stock.demo_shirt_stock.application.service.GetRankedProductsService;
import com.example.shirt.stock.demo_shirt_stock.domain.service.ProductScoringService;
import com.example.shirt.stock.demo_shirt_stock.domain.service.RankingCriterion;
import com.example.shirt.stock.demo_shirt_stock.domain.service.SalesUnitsCriterion;
import com.example.shirt.stock.demo_shirt_stock.domain.service.StockRatioCriterion;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ApplicationConfig {
    @Bean
    public SalesUnitsCriterion salesUnitsCriterion() {
        return new SalesUnitsCriterion();
    }

    @Bean
    public StockRatioCriterion stockRatioCriterion() {
        return new StockRatioCriterion();
    }

    @Bean
    public ProductScoringService productScoringService(List<RankingCriterion> criteria) {
        return new ProductScoringService(criteria);
    }

    @Bean
    public GetRankedProductsUseCase getRankedProductsUseCase(
            ProductRepository productRepository,
            ProductScoringService scoringService) {
        return new GetRankedProductsService(productRepository, scoringService);
    }
}
