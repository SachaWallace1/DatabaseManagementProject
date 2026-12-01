package com.dbproject.model;

import java.time.ZonedDateTime;

public record Transaction(
    int transactionId,
    int employeeId,
    int storeId,
    double totalAmount,
    ZonedDateTime transactionDateTime
) {}
