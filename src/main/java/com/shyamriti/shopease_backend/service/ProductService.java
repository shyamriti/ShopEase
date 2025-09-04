package com.shyamriti.shopease_backend.service;

import com.shyamriti.shopease_backend.model.ProductModel;
import com.shyamriti.shopease_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductModel> getAllProducts() {
        return productRepository.findAll();
    }

    public ProductModel getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductModel not found"));
    }

    public ProductModel createProduct(ProductModel product) {
        return productRepository.save(product);
    }

    public ProductModel updateProduct(Long id, ProductModel updatedProduct) {
        ProductModel existing = getProductById(id);
        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStock(updatedProduct.getStock());
        existing.setImageUrl(updatedProduct.getImageUrl());
        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<ProductModel> getProductsByCategory(String category) {
    return productRepository.findByCategory(category);
}

public List<ProductModel> searchByName(String name) {
    return productRepository.findByNameContainingIgnoreCase(name);
}

public List<ProductModel> getByCategoryAndName(String category, String name) {
    return productRepository.findByCategoryAndNameContainingIgnoreCase(category, name);
}

public List<ProductModel> getProductsSortedByPriceAsc() {
    return productRepository.findAllByOrderByPriceAsc();
}

public List<ProductModel> createMultipleProducts(List<ProductModel> products) {
   // System.out.println(products);
    return productRepository.saveAll(products);
}
}
