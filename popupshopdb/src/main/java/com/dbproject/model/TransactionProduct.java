package com.dbproject.model;

public record TransactionProduct(
    int transactionId,
    int productId,
    int quantitySold
) {}