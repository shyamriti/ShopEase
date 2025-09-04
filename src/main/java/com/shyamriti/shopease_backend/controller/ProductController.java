package com.shyamriti.shopease_backend.controller;

import com.shyamriti.shopease_backend.model.ProductModel;
import com.shyamriti.shopease_backend.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductModel> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductModel getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('Admin')")
    public ProductModel createProduct(@RequestBody ProductModel product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ProductModel updateProduct(@PathVariable Long id, @RequestBody ProductModel product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "ProductModel deleted successfully!";
    }

    @GetMapping("/category/{category}")
public List<ProductModel> getByCategory(@PathVariable String category) {
    return productService.getProductsByCategory(category);
}

@GetMapping("/search")
public List<ProductModel> searchByName(@RequestParam String name) {
    return productService.searchByName(name);
}

@GetMapping("/category/{category}/search")
public List<ProductModel> getByCategoryAndName(@PathVariable String category,
                                          @RequestParam String name) {
    return productService.getByCategoryAndName(category, name);
}

@GetMapping("/sort/price-asc")
public List<ProductModel> getProductsSortedByPriceAsc() {
    return productService.getProductsSortedByPriceAsc();
}

@PostMapping("/bulk")
@PreAuthorize("hasRole('Admin')")
public List<ProductModel> createMultipleProducts(@RequestBody List<ProductModel> products) {
    return productService.createMultipleProducts(products);
}

}
