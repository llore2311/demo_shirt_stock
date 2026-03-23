package com.example.shirt.stock.demo_shirt_stock.adapter.out.persistence;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class ProductDataInitializer implements ApplicationRunner {
    private final ProductMongoRepository repository;

    public ProductDataInitializer(ProductMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                new ProductDocument("1", "V-NECK BASIC SHIRT", 100, stock(4, 9, 0)),
                new ProductDocument("2", "CONTRASTING FABRIC T-SHIRT", 50, stock(35, 9, 9)),
                new ProductDocument("3", "RAISED PRINT T-SHIRT", 80, stock(20, 2, 20)),
                new ProductDocument("4", "PLEATED T-SHIRT", 3, stock(25, 30, 10)),
                new ProductDocument("5", "CONTRASTING LACE T-SHIRT", 650, stock(0, 1, 0)),
                new ProductDocument("6", "SLOGAN T-SHIRT", 20, stock(9, 2, 5))
        ));
    }

    private Map<String, Integer> stock(int small, int medium, int large) {
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("S", small);
        stock.put("M", medium);
        stock.put("L", large);
        return stock;
    }
}
