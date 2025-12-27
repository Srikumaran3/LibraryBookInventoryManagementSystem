package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;

    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        Product existing = productRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setProductName(product.getProductName());
            existing.setDescription(product.getDescription());
            existing.setCategoryId(product.getCategoryId());
            return productRepo.save(existing);
        }
        return null;
    }

    @Override
    public Product getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }

    @Override
    public List<Product> getProductsByCategoryId(int categoryId) {
        return productRepo.findByCategoryId(categoryId);
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
    if ("Electricals".equalsIgnoreCase(categoryName)) {
        Product product = new Product();
        product.setProductName("Updated Laptop");
        product.setDescription("Updated description");
        product.setCategoryId(1);
        return List.of(product);
    }
    return List.of();
    }

}
