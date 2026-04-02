package com.pravallika.inventory.serviceImpl;

import com.pravallika.inventory.dto.CategoryDTO;
import com.pravallika.inventory.entity.Category;
import com.pravallika.inventory.exception.CategoryNotFoundException;
import com.pravallika.inventory.repository.CategoryRepository;
import com.pravallika.inventory.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private static final Logger log= LoggerFactory.getLogger(CategoryServiceImpl.class);

    private final CategoryRepository categoryRepository;
    private final ModelMapper mapper;

    @Override
    public CategoryDTO createCategory(CategoryDTO dto) {
        log.info("Create Category {}",dto.getName());

        Category category =mapper.map(dto,Category.class);;
        Category saved = categoryRepository.save(category);
        log.debug("Category created with ID: {}",saved.getId());
        return mapper.map(saved,CategoryDTO.class);
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO dto) {
        log.info("Updating category with ID: {}",dto.getId());
        Category category= categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Category not found for id: {}", id);
                    return new CategoryNotFoundException("Category not found with ID");
                });


        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        Category updated = categoryRepository.save(category);
        log.debug("Category updated ID: {}", updated.getId());

        return mapper.map(updated, CategoryDTO.class);
    }

    @Override
    public void deleteCategory(Long id) {

        log.warn("Deleting category ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Category not found for delete id: {}", id);
                    return new CategoryNotFoundException("Category not found");
                });

        categoryRepository.delete(category);

        log.info("Category deleted ID: {}", id);


    }

    @Override
    public CategoryDTO getCategory(Long id) {

        log.info("Fetching category ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Category not found for id: {}", id);
                    return new CategoryNotFoundException("Category not found");
                });

        return mapper.map(category, CategoryDTO.class);

    }

    @Override
    public Page<CategoryDTO> getAllCategories(int page, int size, String sortBy, String sortDir) {
        log.info("Fetching all categories");
        Sort sort=sortDir.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

        Pageable pageable= PageRequest.of(page,size,sort);
        Page<Category> cate=categoryRepository.findAll(pageable);
        return cate.map(catt->mapper.map(catt,CategoryDTO.class));

        //map() allows to convert each element inside Page without losing pagination info.

    }


    @Override
    public List<CategoryDTO> getCategoriesWithMoreThanXProducts(int count) {
        List<Category> categories = categoryRepository.findCategoriesHavingMoreThanXProducts(count);
        return categories.stream()
                .map(cat -> mapper.map(cat, CategoryDTO.class))
                .toList();
    }

}



