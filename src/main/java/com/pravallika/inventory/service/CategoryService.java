package com.pravallika.inventory.service;

import com.pravallika.inventory.dto.CategoryDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    CategoryDTO createCategory(CategoryDTO dto);
    CategoryDTO updateCategory(Long id, CategoryDTO dto);
    void deleteCategory(Long id);
    CategoryDTO getCategory(Long id);

    Page<CategoryDTO> getAllCategories(int page, int size, String sortBy, String sortDir);

    List<CategoryDTO> getCategoriesWithMoreThanXProducts(int count);
}
