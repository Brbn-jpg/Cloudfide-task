package com.example.recruitment.records.producer;

import jakarta.validation.constraints.NotBlank;

public record UpdateProducerRecord(
    @NotBlank String oldName,
    @NotBlank String newName
) {}
