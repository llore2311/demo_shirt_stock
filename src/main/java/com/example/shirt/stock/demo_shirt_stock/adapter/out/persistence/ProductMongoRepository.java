package com.example.shirt.stock.demo_shirt_stock.adapter.out.persistence;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductMongoRepository extends MongoRepository<ProductDocument, String> {
}
