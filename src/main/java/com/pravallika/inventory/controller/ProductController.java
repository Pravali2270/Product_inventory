package com.pravallika.inventory.controller;

import com.pravallika.inventory.dto.ApiResponse;
import com.pravallika.inventory.dto.ProductDTO;
import com.pravallika.inventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    //create product → Return 201 CREATED
    @PostMapping("/")
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody ProductDTO dto){
        log.info("API: Create product :{}",dto.getName());

        ProductDTO saved = productService.createProduct(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product created successfully",saved));
    }

   // update product → Return 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(@PathVariable Long id,@RequestBody ProductDTO dto){
        log.info("API: update Product {}",id);
        ProductDTO updated = productService.updateProduct(id, dto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Product updated successfully",updated));
    }

    //delete PRODUCT → Return 204 NO CONTENT

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id){
        log.warn("API : Product deleted",id);

        productService.deleteProduct(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(null);//no body for 204
    }


    //GET PRODUCT BY ID → Return 200 OK
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductById(@PathVariable Long id) {

        log.info("API: Fetch Product {}", id);

        ProductDTO dto = productService.getProductById(id);

        return ResponseEntity
                .ok(ApiResponse.success("Product fetched", dto));
    }

    //GET ALL PRODUCTS (Pagination + Sorting)
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProductDTO>>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir){

        log.info("API: fetch all Products");
        Page<ProductDTO> allProducts = productService.getAllProducts(page, size, sortBy, sortDir);
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully",allProducts));
    }

    //SEARCH PRODUCTS → Return 200 OK
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<ProductDTO>>> searchProducts(
            @RequestParam String keywords,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size){
        log.info("API: search products for keyword '{}'",keywords);
        Page<ProductDTO> products = productService.searchProducts(keywords, page, size);
        return ResponseEntity.ok(ApiResponse.success("search results fetched",products));
    }

    @GetMapping("/expensive")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getExpensiveProducts(
            @RequestParam BigDecimal price) {

        List<ProductDTO> list = productService.getExpensiveProducts(price);

        return ResponseEntity.ok(
                ApiResponse.success("Expensive products fetched", list)
        );
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> filterByPriceRange(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {

        log.info("API: Filter products by price range {} - {}", min, max);

        List<ProductDTO> dtos = productService.filterByPriceRange(min, max);

        return ResponseEntity.ok(
                ApiResponse.success("Filtered products fetched successfully", dtos)
        );
    }

    @PostMapping("/{id}/upload-image")
    public ResponseEntity<ApiResponse<ProductDTO>> uploadImage(
            @PathVariable Long id,
            @RequestParam("image") MultipartFile file) throws IOException {

        log.info("API: Uploading image for productId={}", id);

        ProductDTO dto = productService.uploadProductImage(id, file);

        return ResponseEntity.ok(
                ApiResponse.success("Image uploaded successfully", dto)
        );
    }

    }
