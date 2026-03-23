package com.example.shirt.stock.demo_shirt_stock.application.port.out;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll();
}
