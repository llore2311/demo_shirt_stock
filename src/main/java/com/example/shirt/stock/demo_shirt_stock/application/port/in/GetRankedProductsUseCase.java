package com.example.shirt.stock.demo_shirt_stock.application.port.in;

import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankingWeights;

import java.util.List;

public interface GetRankedProductsUseCase {
    List<RankedProduct> getRankedProducts(RankingWeights weights);
}
