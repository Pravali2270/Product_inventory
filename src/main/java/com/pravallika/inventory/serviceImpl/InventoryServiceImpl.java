package com.pravallika.inventory.serviceImpl;

import com.pravallika.inventory.dto.InventoryDTO;
import com.pravallika.inventory.entity.Product;
import com.pravallika.inventory.entity.ProductInventory;
import com.pravallika.inventory.entity.ProductInventoryId;
import com.pravallika.inventory.exception.InventoryNotFoundException;
import com.pravallika.inventory.exception.ProductNotFoundException;
import com.pravallika.inventory.repository.InventoryRepository;
import com.pravallika.inventory.repository.ProductRepository;
import com.pravallika.inventory.service.InventoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {


    private final InventoryRepository inventoryRepo;
    private final ProductRepository productRepo;
    private final ModelMapper mapper;

    @Override
    @Transactional
    public InventoryDTO updateStock(InventoryDTO dto) {
        log.info("Updating stock for productId={} warehouseId={}",
                dto.getProductId(), dto.getWarehouseId());

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        ProductInventoryId id =
                new ProductInventoryId(dto.getProductId(), dto.getWarehouseId());

        //PESSIMISTIC LOCK to prevent race conditions
        ProductInventory inventory = inventoryRepo.lockInventoryRow(id);

        if (inventory == null) {
            inventory = new ProductInventory();
            inventory.setId(id);
            inventory.setProduct(product);
        }

        inventory.setStockQuantity(dto.getStockQuantity());
        inventory.setWarehouseName(dto.getWarehouseName());

        ProductInventory saved = inventoryRepo.save(inventory);

        log.debug("Inventory updated successfully for productId={}", dto.getProductId());
        return mapper.map(saved, InventoryDTO.class);
    }

    @Override
    public InventoryDTO getInventory(Long productId, Long warehouseId) {
        log.info("Fetching Inventory for productId={} warehouse={} ", productId, warehouseId);

        ProductInventoryId id = new ProductInventoryId(productId, warehouseId);
        ProductInventory inventory = inventoryRepo.findWithProducts(id);

        if (inventory == null) {
            throw new InventoryNotFoundException("Inventory not found");
        }
        return mapper.map(inventory, InventoryDTO.class);
    }

    @Override
    @Transactional
    public InventoryDTO createInventory(InventoryDTO dto) {

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        ProductInventoryId id = new ProductInventoryId(dto.getProductId(), dto.getWarehouseId());

        ProductInventory inventory = inventoryRepo.findById(id).orElse(null);

        if (inventory == null) {
            inventory = new ProductInventory();
            inventory.setId(id);
            inventory.setProduct(product);
        }

        inventory.setStockQuantity(dto.getStockQuantity());
        inventory.setWarehouseName(dto.getWarehouseName());

        ProductInventory saved = inventoryRepo.save(inventory);
        return mapper.map(saved, InventoryDTO.class);
    }

    @Override
    public List<InventoryDTO> getAllInventory() {
        List<ProductInventory> inventory = inventoryRepo.findAll();
        return inventory.stream()
                .map(inv -> mapper.map(inv, InventoryDTO.class))
                .toList();

    }

    @Override
    @Transactional
    public void deleteInventory(Long productId, Long warehouseId) {

        ProductInventoryId id = new ProductInventoryId(productId, warehouseId);

        if (!inventoryRepo.existsById(id)) {
            throw new InventoryNotFoundException("Inventory not found");
        }


    }
}