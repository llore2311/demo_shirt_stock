package com.example.shirt.stock.demo_shirt_stock.application.service;

import com.example.shirt.stock.demo_shirt_stock.application.port.in.GetRankedProductsUseCase;
import com.example.shirt.stock.demo_shirt_stock.application.port.out.ProductRepository;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;
import com.example.shirt.stock.demo_shirt_stock.domain.service.ProductScoringService;

import java.util.List;

public class GetRankedProductsService implements GetRankedProductsUseCase {
    private final ProductRepository productRepository;
    private final ProductScoringService scoringService;

    public GetRankedProductsService(ProductRepository productRepository, ProductScoringService scoringService) {
        this.productRepository = productRepository;
        this.scoringService = scoringService;
    }

    @Override
    public List<RankedProduct> getRankedProducts(RankingWeights weights) {
        List<Product> products = productRepository.findAll();
        return scoringService.rank(products, weights);
    }

}


