// src/main/java/com/example/products/DataInitializer.java
package com.example.products;

import com.example.products.product.Product;
import com.example.products.product.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(ProductRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                    new Product("Laptop Pro", "16GB RAM, 512GB SSD", new BigDecimal("4999.99"), true, 10),
                    new Product("Auriculares", "Bluetooth 5.3", new BigDecimal("199.90"), false, 0),
                    new Product("Monitor 27\"", "QHD 165Hz", new BigDecimal("1399.00"), true, 15),
                    new Product("Teclado Mecánico", "Switches rojos", new BigDecimal("289.00"), false, 0)
                ));
            }
        };
    }
}
