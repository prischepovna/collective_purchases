package com.purchases.collectivepurchases.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductShortDTO {

    private Long id;
    private String name;
    private String description;
    private BigDecimal basePrice;
    private String imageUrl;
}