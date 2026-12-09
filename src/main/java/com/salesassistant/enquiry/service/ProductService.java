package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.entity.Product;
import com.salesassistant.enquiry.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    public List<Product> uploadProducts(MultipartFile file) {

        List<Product> products = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.isBlank()) {
                    continue;
                }

                String[] values = line.split(",", -1);

                if (values.length != 3) {
                    throw new IllegalArgumentException("Invalid CSV format");
                }

                String name = values[0].trim();
                String description = values[1].trim();
                BigDecimal price = new BigDecimal(values[2].trim());

                if (name.isBlank() || price.signum() < 0) {
                    throw new IllegalArgumentException("Invalid product details");
                }

                Product product = new Product(name, description, price);
                products.add(product);
            }

            return productRepository.saveAll(products);

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload product CSV: " + e.getMessage(), e);
        }
    }
}
