package com.example.recruitment.dto;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import lombok.Data;

@Data
public class GetAllProductsDto {
    private UUID id;
    private String name;
    private BigDecimal price;
    private String producerName;
    private Map<String, Object> attributes;
}
