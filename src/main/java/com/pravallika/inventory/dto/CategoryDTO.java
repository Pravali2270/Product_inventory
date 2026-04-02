package com.pravallika.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Setter
@Getter
public class CategoryDTO {

    private Long id;

    @NotBlank(message = "Category name cannot be empty")
    private String name;

    private String description;

}
