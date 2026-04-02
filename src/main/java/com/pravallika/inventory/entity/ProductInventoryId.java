package com.pravallika.inventory.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductInventoryId implements Serializable {

    /*
    A composite key means a table where two or more columns together form the primary key.
     One field cannot uniquely identify a row so  Combination of fields is needed → Composite Key

     @EmbeddedId is used when you want to embed a composite key inside an entity.
     why we need EmbeddedId->
            To represent composite primary keys cleanly
            To avoid multiple @Id annotations
     */

    private Long productId;
    private Long warehouseId;
}
