package com.dbproject.model;

import java.time.LocalDate;

public record Store(
    int storeId,
    String streetAddress,
    String city,
    String state,
    String zipCode,
    LocalDate leaseStartDate,
    LocalDate leaseEndDate
) {}