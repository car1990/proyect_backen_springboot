// src/main/java/com/example/products/product/ProductRepository.java
package com.example.products.product;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByOnOfferTrue();
}

