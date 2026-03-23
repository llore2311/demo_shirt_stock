package com.example.shirt.stock.demo_shirt_stock.adapter.out.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

@Document("products")
public class ProductDocument {
    @Id
    private String id;
    private String name;
    private int salesUnits;
    private Map<String, Integer> stockBySize;

    public ProductDocument() {
    }

    public ProductDocument(String id, String name, int salesUnits, Map<String, Integer> stockBySize) {
        this.id = id;
        this.name = name;
        this.salesUnits = salesUnits;
        this.stockBySize = stockBySize;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalesUnits() {
        return salesUnits;
    }

    public Map<String, Integer> getStockBySize() {
        return stockBySize;
    }
}
