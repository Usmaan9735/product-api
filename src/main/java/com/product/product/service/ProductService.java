package com.product.product.service;

import com.product.product.entity.Product;
import com.product.product.repository.ProductRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class ProductService {


    @Autowired
    private ProductRepository productRepository;


    public Product save(Product product) {
        return productRepository.save(product);

    }
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


    public Optional<Product> getProductById(Long id) {
        // Correct usage of findById with an argument
        return productRepository.findById(id);
    }


    public void updateProduct(Long id, Product product) {
        product.setId(id);  // Set the ID to the product (so we know which product to update)
        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);  // De
    }
}