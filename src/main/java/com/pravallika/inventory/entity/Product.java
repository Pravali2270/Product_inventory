package com.pravallika.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name="products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE products SET deleted = true WHERE id = ? AND version = ?")//override delete Query
@Where(clause = "deleted = false")//hides deleted products everywhere
@DynamicUpdate//fixes the parameter count mismatch
public class Product {

    /*
    Many Products belong to One Category
    Product can have inventory(stock of items) in multiple warehouses (handled with composite key entity)
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="product name cannot be empty")
    private String name;

    private String description;

    @NotNull(message = "price is required")
    @DecimalMin(value="0.0.", inclusive = false)
    private BigDecimal price;

    private String imagePath;

    @ManyToOne//many products one category
    @JoinColumn(name="category_id")
    private Category category;

    @Column(name = "deleted")
    private boolean deleted = false;

    @Version
    private Long version;

    /*
    When multiple users update the same product
    When price or stock quantity updates should not overwrite each other
    Spring Data automatically throws: OptimisticLockException if version mismatch
     */

}
