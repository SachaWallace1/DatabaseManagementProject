package com.dbproject.model;

import java.time.LocalDateTime;

public record Transaction(
    int transactionId,
    int employeeId,
    int storeId,
    double totalAmount,
    LocalDateTime transactionDateTime,
    String employeeName
) {}
