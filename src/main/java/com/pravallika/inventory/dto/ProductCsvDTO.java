package com.pravallika.inventory.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductCsvDTO {

    private String name;
    private String description;
    private BigDecimal price;
    private Long categoryId;

}
