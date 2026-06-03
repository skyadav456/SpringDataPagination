package com.sharad.pagination.repository;

import com.sharad.pagination.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product,Long> {

    // no need to write its already provided by JPA
    //Page<Product> findAll(Pageable pageable);

    // filtering

    Page<Product> findByCategory(String category, Pageable pageable);

    // if you want the dynamic searching like keyword= laptop
    @Query("""
       SELECT p
       FROM Product p
       WHERE LOWER(p.name)
       LIKE LOWER(CONCAT('%', :keyword, '%'))
       """)
    Page<Product> searchProducts(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}
