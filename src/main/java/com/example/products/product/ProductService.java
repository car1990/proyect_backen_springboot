package com.example.products.product;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;





@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }

    public List<Product> findAll() { return repository.findAll(); }
    public Product findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }
    public Product create(Product p) { p.setId(null); return repository.save(p); }
    public Product update(Long id, Product p) {
        Product db = findById(id);
        db.setName(p.getName());
        db.setDescription(p.getDescription());
        db.setPrice(p.getPrice());
        db.setOnOffer(p.isOnOffer());
        db.setDiscount(p.getDiscount());
        return repository.save(db);
    }
    public void delete(Long id) { repository.deleteById(id); }
    public List<Product> findOffers() { return repository.findByOnOfferTrue(); }
}

