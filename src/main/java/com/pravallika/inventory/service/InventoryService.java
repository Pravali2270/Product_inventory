package com.pravallika.inventory.service;

import com.pravallika.inventory.dto.InventoryDTO;

import java.util.List;

public interface InventoryService {


    InventoryDTO updateStock(InventoryDTO dto);
    InventoryDTO getInventory(Long productId, Long warehouseId);
    InventoryDTO createInventory(InventoryDTO dto);
    List<InventoryDTO> getAllInventory();
    void deleteInventory(Long productId, Long warehouseId);

}
