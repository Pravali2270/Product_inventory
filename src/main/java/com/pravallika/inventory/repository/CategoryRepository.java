package com.pravallika.inventory.repository;

import com.pravallika.inventory.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    //Finding categories with product count > X
    @Query("""
        SELECT c 
        FROM Category c 
        JOIN Product p ON p.category.id = c.id
        WHERE c.deleted = false
        GROUP BY c.id
        HAVING COUNT(p) > :count
    """)
    List<Category> findCategoriesHavingMoreThanXProducts(int count);

}
