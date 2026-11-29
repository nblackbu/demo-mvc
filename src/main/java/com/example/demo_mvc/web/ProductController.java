package com.example.demo_mvc.web;

import com.example.demo_mvc.model.Product;
import com.example.demo_mvc.model.Test;
import com.example.demo_mvc.repository.ProductRepository;
import com.example.demo_mvc.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;


    public ProductController(ProductService productService, ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.productService = productService;
    }

    @GetMapping
    public String list(@RequestParam(value = "category", required = false) String category,
                       @RequestParam(value = "name", required = false) String name, Model model) {
        List<Product> products = (category == null || category.isBlank()) ? productService.findAll() : productService.findByCategory(category);

        model.addAttribute("products", products);
        model.addAttribute("categories", productService.categories());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("message", "Добро пожаловать в магазин!");

        return "products";
    }

    @GetMapping("/{testId}")
    public String details(@PathVariable("testId") Long id, Model model) {
        productRepository.findById(id).orElseThrow(() -> new RuntimeException());
        model.addAttribute("product", productService.findById(id));
        return "product"; // view
    }


    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", productService.categories());
        return "create-product-form";
    }

    @PostMapping
    public String create(@ModelAttribute Product product) {
        productService.save(product);
        return "redirect:/products";
    }

}
