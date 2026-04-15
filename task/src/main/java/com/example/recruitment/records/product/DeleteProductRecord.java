package com.example.recruitment.records.product;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record DeleteProductRecord(
    @NotNull UUID id
) {}
