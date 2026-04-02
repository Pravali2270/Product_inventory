package com.pravallika.inventory.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Setter
@Getter
public class InventoryDTO {

    @NotNull
    private Long productId;

    @NotNull
    private Long warehouseId;

    @NotNull
    private Integer stockQuantity;

    private String warehouseName;

}
