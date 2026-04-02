package com.pravallika.inventory.serviceImpl;

import com.pravallika.inventory.dto.ProductDTO;
import com.pravallika.inventory.entity.Category;
import com.pravallika.inventory.entity.Product;
import com.pravallika.inventory.exception.CategoryNotFoundException;
import com.pravallika.inventory.exception.ProductNotFoundException;
import com.pravallika.inventory.repository.CategoryRepository;
import com.pravallika.inventory.repository.ProductRepository;
import com.pravallika.inventory.service.ProductService;
import com.pravallika.inventory.util.FileUploadUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper mapper;
    private final FileUploadUtil fileUploadUtil;

    @Override
    @CacheEvict(value = {"products", "productById"}, allEntries = true)
    public ProductDTO createProduct(ProductDTO dto) {

        log.info("Creating product DTO: {}", dto);

        // Validate Category
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        //  Create Product manually (do NOT use ModelMapper here)
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(category);
        product.setImagePath(null);      // no image yet
        product.setDeleted(false);

        // Save Product
        Product saved = productRepository.save(product);

        //  Convert back to DTO
        ProductDTO response = mapper.map(saved, ProductDTO.class);
        response.setCategoryId(category.getId());   //manually set categoryId

        return response;
    }

    @Override
    @CacheEvict(value = {"products", "productById"}, allEntries = true)
    public ProductDTO updateProduct(Long id, ProductDTO dto) {

        log.info("Updating product ID: {}", id);

        // Fetch existing product
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("product not found"));

        // Validate category
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        // UPDATE ONLY ALLOWED FIELDS (MANUAL, NOT MAPPER)
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(category);

        //KEEP existing imagePath & version


        //  Save updated product
        Product updated = productRepository.save(product);

        // Convert entity → DTO
        ProductDTO response = mapper.map(updated, ProductDTO.class);
        response.setCategoryId(category.getId());

        return response;
    }

    @Override
    @CacheEvict(value = {"products", "productById"}, allEntries = true)
    public void deleteProduct(Long id) {
        log.warn("Deleting Product ID : {}",id);
        Product product = productRepository.findById(id).
                orElseThrow(() -> {
                    log.error("product not found for delete id: {}", id);
                    return new ProductNotFoundException("product not found");
                });

        productRepository.delete(product);   //triggers soft delete SQL
        log.info("product id deleted: {}",id);
    }

    @Override
    @Cacheable(value="productId,key=#id")
    public ProductDTO getProductById(Long id) {
        log.info("Fetching product for Id :{}",id);
        Product product = productRepository.findById(id).
                orElseThrow(() -> {
                    log.error("product not found for id: {}" + id);
                    return new ProductNotFoundException("product not found");
                });
        log.debug("Fetched product :{}"+product.getName());
        return mapper.map(product,ProductDTO.class);
    }
//Whenever product is UPDATED/DELETED/CREATED, we must clear outdated cache->cacheEvict
    @Cacheable(value = "products")
    @Override
    public Page<ProductDTO> getAllProducts(int page, int size, String sortBy, String sortDir) {
        log.info("Fetching all products page={} size={} sortBy={} sortDir={}",page,size,sortBy,sortDir);
        //Creating Sort object and storing result after sorting
        Sort sort=sortDir.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending(): Sort.by(sortBy).descending();

        Pageable pageable=PageRequest.of(page,size,sort);
        Page<Product> products = productRepository.findAll(pageable);

        return products.map(prod->mapper.map(prod,ProductDTO.class));
    }

    @Override
    public Page<ProductDTO> searchProducts(String name, int page, int size) {
        log.info("Searching products with keyword={}", name);

        Pageable pag = PageRequest.of(page,size);
        Page<Product> products = productRepository.findByNameContainingIgnoreCase(name, pag);
        return products.map(prod -> mapper.map(prod, ProductDTO.class));
    }


    @Override
    public List<ProductDTO> getExpensiveProducts(BigDecimal price) {
        List<Product> products = productRepository.findExpensiveProducts(price);
        return products.stream()
                .map(p -> mapper.map(p, ProductDTO.class))
                .toList();
    }

    @Override
    public List<ProductDTO> filterByPriceRange(BigDecimal min, BigDecimal max) {

        log.info("Filtering products between {} and {}", min, max);

        List<Product> products = productRepository.filterByPriceRange(min, max);

        return products.stream()
                .map(product -> mapper.map(product, ProductDTO.class))
                .toList();
    }

    @Override
    public ProductDTO uploadProductImage(Long productId, MultipartFile file) throws IOException {

        log.info("Uploading product image for productId={}", productId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        String uploadDir = "uploads/";
        String fileName = fileUploadUtil.saveFile(uploadDir, file);

        product.setImagePath(fileName);
        Product saved = productRepository.save(product);
        return mapper.map(saved, ProductDTO.class);
    }


    @Async
    public void sendProductReportAsync() {
        log.info("Sending product report asynchronously...");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ignored) {}
        log.info("Report sent!");
    }

}
