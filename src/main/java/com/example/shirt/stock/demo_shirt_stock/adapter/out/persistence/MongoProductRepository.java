package com.example.shirt.stock.demo_shirt_stock.adapter.out.persistence;

import com.example.shirt.stock.demo_shirt_stock.application.port.out.ProductRepository;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MongoProductRepository implements ProductRepository {
    private final ProductMongoRepository repository;
    private final ProductDocumentMapper mapper;

    public MongoProductRepository(ProductMongoRepository repository, ProductDocumentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}

