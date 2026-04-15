package com.example.recruitment.records.product;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record UpdateProductRecord(
    @NotNull UUID id,
    String newName,
    BigDecimal newPrice,
    Map<String, Object> attributes
) {}
