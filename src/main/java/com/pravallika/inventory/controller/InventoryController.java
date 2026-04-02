package com.pravallika.inventory.controller;

import com.pravallika.inventory.dto.ApiResponse;
import com.pravallika.inventory.dto.InventoryDTO;
import com.pravallika.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;


    //Get Inventory → 200 OK
    @GetMapping
    public ResponseEntity<ApiResponse<InventoryDTO>> getInventory(
            @RequestParam Long productId,
            @RequestParam Long warehouseId) {

        log.info("API: Get Inventory productId={} warehouseId={}", productId, warehouseId);
        InventoryDTO dto = inventoryService.getInventory(productId, warehouseId);

        return ResponseEntity
                .ok(ApiResponse.success("Inventory fetched successfully", dto));
    }


    //Update Stock → 200 OK
    @PutMapping
    public ResponseEntity<ApiResponse<InventoryDTO>> updateStock(@RequestBody InventoryDTO dto) {
        log.info("API: Update Stock");

        InventoryDTO updated = inventoryService.updateStock(dto);
        return ResponseEntity
                .ok(ApiResponse.success("Stock updated successfully", updated));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InventoryDTO>> createInventory(@RequestBody InventoryDTO dto) {

        log.info("API: Create Inventory productId={} warehouseId={}", dto.getProductId(), dto.getWarehouseId());

        InventoryDTO saved = inventoryService.createInventory(dto);

        return ResponseEntity.ok(
                ApiResponse.success("Inventory created successfully", saved)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<InventoryDTO>>> getAllInventory() {
        log.info("API: Get All Inventory");

        List<InventoryDTO> dtos = inventoryService.getAllInventory();

        return ResponseEntity.ok(
                ApiResponse.success("All inventory fetched", dtos)
        );
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteInventory(
            @RequestParam Long productId,
            @RequestParam Long warehouseId) {

        log.warn("API: Delete Inventory productId={} warehouseId={}", productId, warehouseId);
        inventoryService.deleteInventory(productId, warehouseId);

        return ResponseEntity.noContent().build();
    }


}
