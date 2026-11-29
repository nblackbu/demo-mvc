package com.example.demo_mvc.service;

import com.example.demo_mvc.exception.ProductNotFoundException;
import com.example.demo_mvc.model.Product;
import com.example.demo_mvc.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Товар не найден: id=" + id));
    }

    public List<Product> findByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<String> categories() {
        return List.of("phones", "laptops", "books");
    }
}
