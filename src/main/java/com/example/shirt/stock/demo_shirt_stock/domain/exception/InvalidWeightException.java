package com.example.shirt.stock.demo_shirt_stock.domain.exception;

public class InvalidWeightException extends RuntimeException {
    public InvalidWeightException(String message) {
        super(message);
    }
}
