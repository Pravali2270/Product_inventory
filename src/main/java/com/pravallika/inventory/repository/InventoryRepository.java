package com.pravallika.inventory.repository;

import com.pravallika.inventory.entity.ProductInventory;
import com.pravallika.inventory.entity.ProductInventoryId;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InventoryRepository extends JpaRepository<ProductInventory, ProductInventoryId> {

    //avoid N+1 issue and loads Product + Inventory together
    // fetch ProductInventory along with its Product in one single query, based on a composite ID.
    @Query("SELECT i FROM ProductInventory i JOIN FETCH i.product WHERE i.id=:id")
    ProductInventory findWithProducts(@Param("id") ProductInventoryId id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT i FROM ProductInventory i WHERE i.id=:id")
    ProductInventory lockInventoryRow(@Param("id") ProductInventoryId id);

    /*
        Where to Add Pessimistic Locking (@Lock):
        Used when multiple transactions try to update the same row at the same time.
        Best suited for Inventory update
        Because stock update must be safe and atomic


        This prevents two people from updating stock quantity at same time
        Blocks row until transaction completes
     */


}
