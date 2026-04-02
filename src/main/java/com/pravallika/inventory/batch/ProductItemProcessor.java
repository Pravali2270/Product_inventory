package com.pravallika.inventory.batch;

import com.pravallika.inventory.dto.ProductCsvDTO;
import com.pravallika.inventory.entity.Category;
import com.pravallika.inventory.entity.Product;
import com.pravallika.inventory.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
@Slf4j
@RequiredArgsConstructor
public class ProductItemProcessor implements ItemProcessor<ProductCsvDTO, Product> {


    private final CategoryRepository categoryRepo;

    @Override
    public Product process(ProductCsvDTO item) {

        log.info("Processing CSV row: {}", item);

        Category category = categoryRepo.findById(item.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found: " + item.getCategoryId()));

        return Product.builder()
                .name(item.getName())
                .description(item.getDescription())
                .price(item.getPrice())
                .category(category)
                .deleted(false)
                .build();
    }

}
