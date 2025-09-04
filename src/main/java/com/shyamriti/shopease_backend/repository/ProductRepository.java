package com.shyamriti.shopease_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shyamriti.shopease_backend.model.ProductModel;

@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Long> {
    List<ProductModel> findByCategory(String category);

    List<ProductModel> findByNameContainingIgnoreCase(String name);

    List<ProductModel> findByCategoryAndNameContainingIgnoreCase(String category, String name);

    List<ProductModel> findAllByOrderByPriceAsc();

    List<ProductModel> findAllByOrderByPriceDesc();
}
