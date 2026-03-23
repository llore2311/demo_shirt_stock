package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.application.port.in.GetRankedProductsUseCase;
import com.example.shirt.stock.demo_shirt_stock.domain.model.RankedProduct;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class RankingController {
    private final GetRankedProductsUseCase useCase;

    public RankingController(GetRankedProductsUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/ranking")
    public RankingResponse rankProducts(@Valid @RequestBody RankingRequest request) {
        List<RankedProduct> rankedProducts = useCase.getRankedProducts(request.toRankingWeights());
        return RankingResponse.from(rankedProducts);
    }
}
