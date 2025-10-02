package com.example.ex_8_5.controller;

import com.example.ex_8_5.model.Product;
import com.example.ex_8_5.services.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController( ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String viewProducts(Model model) {
        var products = productService.findAll();
        model.addAttribute("products", products);

        return "product.html";
    }

    @PostMapping("/products")
    public String addProduct(Product p, Model model) {
//        Product p = new Product();
//        p.setName(name);
//        p.setPrice(price);
        productService.addProduct(p);

        var products = productService.findAll();
        model.addAttribute("products", products);

        return "product.html";
    }


}
