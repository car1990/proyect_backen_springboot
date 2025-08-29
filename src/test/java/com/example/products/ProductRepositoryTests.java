package com.example.products;

import com.example.products.product.Product;
import com.example.products.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTests {

    @Autowired
    ProductRepository repo;

    @Test
    void persistAndQuery() {
        repo.save(new Product("A","", new BigDecimal("10.00"), true, 5));
        repo.save(new Product("B","", new BigDecimal("20.00"), false, 0));

        List<Product> offers = repo.findByOnOfferTrue();
        assertEquals(1, offers.size());
        assertEquals("A", offers.get(0).getName());
    }
}
