package com.example.recruitment.records.product;

import java.math.BigDecimal;
import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRecord(
    @NotBlank String name,
    @NotNull BigDecimal price,
    @NotBlank String producerName,
    Map<String, Object> attributes
) {}
