package com.pravallika.inventory.controller;

import com.pravallika.inventory.dto.ApiResponse;
import com.pravallika.inventory.dto.CategoryDTO;
import com.pravallika.inventory.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    // CREATE CATEGORY → 201 CREATED
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryDTO>> createCategory(@RequestBody CategoryDTO dto) {

        log.info("API: Create Category {}", dto.getName());

        CategoryDTO saved = categoryService.createCategory(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Category created successfully", saved));
    }

    // UPDATE CATEGORY → 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryDTO>> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryDTO dto) {

        log.info("API: Update Category {}", id);

        CategoryDTO updated = categoryService.updateCategory(id, dto);

        return ResponseEntity
                .ok(ApiResponse.success("Category updated successfully", updated));
    }

    // DELETE CATEGORY → 204 NO CONTENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        log.warn("API: Delete Category {}", id);

        categoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }

    // GET CATEGORY → 200 OK
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategory(@PathVariable Long id) {

        log.info("API: Get Category {}", id);

        CategoryDTO dto = categoryService.getCategory(id);

        return ResponseEntity
                .ok(ApiResponse.success("Category fetched successfully", dto));
    }


    //GET ALL CATEGORIES (PAGINATION + SORTING) → 200 OK
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CategoryDTO>>> getAllCategoriesPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        log.info("API: Get All Categories (Paginated) Page={} Size={} SortBy={} SortDir={}",
                page, size, sortBy, sortDir);

        Page<CategoryDTO> categories = categoryService.getAllCategories(page, size, sortBy, sortDir);

        return ResponseEntity
                .ok(ApiResponse.success("Categories fetched successfully", categories));
    }


    @GetMapping("/filter/by-product-count")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getCategoriesWithMoreThanXProducts(
            @RequestParam int count) {

        log.info("API: Get categories having more than {} products", count);
        List<CategoryDTO> categories =
                categoryService.getCategoriesWithMoreThanXProducts(count);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Categories fetched successfully",
                        categories
                )
        );
    }
}
