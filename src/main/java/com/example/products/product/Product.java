// src/main/java/com/example/products/product/Product.java
package com.example.products.product;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) private String name;
    private String description;

    @Column(nullable = false) private BigDecimal price;
    @Column(nullable = false) private boolean onOffer = false;
    @Column(nullable = false) private int discount = 0; // 0-100 %

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public Product() {}
    public Product(String name, String description, BigDecimal price, boolean onOffer, int discount) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.onOffer = onOffer;
        this.discount = discount;
    }

    public Long getId() { return id; }           public void setId(Long id) { this.id = id; }
    public String getName() { return name; }     public void setName(String name) { this.name = name; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public BigDecimal getPrice() { return price; } public void setPrice(BigDecimal p) { this.price = p; }
    public boolean isOnOffer() { return onOffer; } public void setOnOffer(boolean v) { this.onOffer = v; }
    public int getDiscount() { return discount; } public void setDiscount(int d) { this.discount = d; }
    public Instant getCreatedAt() { return createdAt; } public void setCreatedAt(Instant t) { this.createdAt = t; }
}

