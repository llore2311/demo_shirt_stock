package com.example.shirt.stock.demo_shirt_stock.adapter.out.persistence;

import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.domain.model.ProductId;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Size;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Stock;

import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class ProductDocumentMapper {
    public Product toDomain(ProductDocument document) {
        Map<Size, Integer> stockBySize = new EnumMap<>(Size.class);
        Map<String, Integer> documentStock = document.getStockBySize();
        if (documentStock != null) {
            for (Map.Entry<String, Integer> entry : documentStock.entrySet()) {
                stockBySize.put(Size.fromKey(entry.getKey()), entry.getValue());
            }
        }
        Stock stock = Stock.of(stockBySize);
        return new Product(new ProductId(document.getId()), document.getName(), document.getSalesUnits(), stock);
    }

    public ProductDocument toDocument(Product product) {
        Map<String, Integer> stockBySize = new LinkedHashMap<>();
        for (Size size : Size.values()) {
            stockBySize.put(size.name(), product.stock().quantity(size));
        }
        return new ProductDocument(product.id().value(), product.name(), product.salesUnits(), stockBySize);
    }
}

