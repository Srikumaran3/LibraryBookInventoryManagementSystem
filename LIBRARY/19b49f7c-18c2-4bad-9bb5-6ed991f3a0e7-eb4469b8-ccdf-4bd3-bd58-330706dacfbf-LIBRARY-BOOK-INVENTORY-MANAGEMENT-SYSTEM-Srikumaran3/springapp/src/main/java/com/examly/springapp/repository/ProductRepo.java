package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(int categoryId);

    Product findByProductName(String productName);

    @Query(value = "SELECT p.* FROM product p JOIN category c ON p.category_id = c.category_id WHERE c.category_name = :name", nativeQuery = true)
    List<Product> findByCategoryName(@Param("name") String categoryName);
}
