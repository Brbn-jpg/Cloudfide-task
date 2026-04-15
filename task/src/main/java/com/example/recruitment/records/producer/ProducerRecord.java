package com.example.recruitment.records.producer;

import jakarta.validation.constraints.NotBlank;

public record ProducerRecord(
    @NotBlank String name
) {}
