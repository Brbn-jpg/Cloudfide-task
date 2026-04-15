package com.example.recruitment.records.product;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UpdateProductRecord(
    @NotNull UUID id,
    String newName,
    @Positive BigDecimal newPrice,
    Map<String, Object> attributes
) {}
