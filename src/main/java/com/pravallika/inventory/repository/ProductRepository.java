package com.pravallika.inventory.repository;


import com.pravallika.inventory.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    //Repositories extend JPARepository to perform CRUD, pagination, sorting.

    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);


    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max")
    List<Product> filterByPriceRange(BigDecimal min,BigDecimal max);


    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(BigDecimal price);

    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

}
