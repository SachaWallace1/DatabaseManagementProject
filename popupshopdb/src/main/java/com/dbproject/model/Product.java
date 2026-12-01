package com.dbproject.model;

public record Product(
    int productId,
    String productName,
    double price
) {}
