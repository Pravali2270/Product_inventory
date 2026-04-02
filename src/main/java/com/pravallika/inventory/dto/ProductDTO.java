package com.pravallika.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Setter
@Getter
public class ProductDTO {

    private Long id;

    @NotBlank(message="product name cannot be empty")
    private String name;

    private String description;

    @NotNull(message = "price is required")
    @DecimalMin(value="0.0", inclusive = false)
    private BigDecimal price;

    private String imagePath;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}
