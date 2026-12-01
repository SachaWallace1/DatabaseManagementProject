package com.dbproject.model;

import java.time.LocalDate;

public record Employee(
    int employeeId,
    int storeId,
    String firstName,
    String lastName,
    double hourlyRate
) {}
