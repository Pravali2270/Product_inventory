package com.pravallika.inventory.service;

import com.pravallika.inventory.dto.ProductDTO;
import com.pravallika.inventory.entity.Product;
import com.pravallika.inventory.exception.CategoryNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    ProductDTO createProduct(ProductDTO dto) throws CategoryNotFoundException;
    ProductDTO updateProduct(Long id, ProductDTO dto) throws CategoryNotFoundException;
    void deleteProduct(Long id);
    ProductDTO getProductById(Long id);
    Page<ProductDTO> getAllProducts(int page, int size, String sortBy, String sortDir);
    Page<ProductDTO> searchProducts(String keywords, int page, int size);

    List<ProductDTO> getExpensiveProducts(BigDecimal price);
    List<ProductDTO> filterByPriceRange(BigDecimal min, BigDecimal max);

    public ProductDTO uploadProductImage(Long productId, MultipartFile file) throws IOException;

}
