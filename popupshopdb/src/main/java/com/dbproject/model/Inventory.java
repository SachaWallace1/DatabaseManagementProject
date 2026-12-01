package com.dbproject.model;

public record Inventory(
    int storeId,
    int productId,
    int stockQuantity
) {}