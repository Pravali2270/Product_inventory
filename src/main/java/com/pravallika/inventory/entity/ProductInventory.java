package com.pravallika.inventory.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product_inventory")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ProductInventory {

     /*
    A composite key means a table where two or more columns together form the primary key.
     One field cannot uniquely identify a row so  Combination of fields is needed → Composite Key

     @EmbeddedId is used when you want to embed a composite key inside an entity.
     why we need EmbeddedId->
            To represent composite primary keys cleanly
            To avoid multiple @Id annotations
     */

    @EmbeddedId
    private ProductInventoryId id;

    @ManyToOne //ProductInventory belongs to one Product
    @MapsId("productId") //maps productId from compositeKey and @MapsId binds FK to embedded key
    @JoinColumn(name="product_id")
    private Product product;//FK + PK (same column)

    @NotNull
    private Integer stockQuantity;

    private String warehouseName;

    @Version
    private Long version;
}
