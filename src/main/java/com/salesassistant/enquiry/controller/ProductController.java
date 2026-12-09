package com.salesassistant.enquiry.controller;

import com.salesassistant.enquiry.service.ProductService;
import org.springframework.web.bind.annotation.*;
import com.salesassistant.enquiry.entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/upload")
    public ResponseEntity<List<Product>> uploadProducts(
            @RequestParam("file") MultipartFile file) {

        List<Product> products = productService.uploadProducts(file);

        return ResponseEntity.ok(products);
    }
}
