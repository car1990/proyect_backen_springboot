package com.example.products;

import com.example.products.product.Product;
import com.example.products.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTests {

    @Autowired
    MockMvc mvc;

    @Autowired
    ProductRepository repo;

    @BeforeEach
    void reset() {
        repo.deleteAll();
        repo.save(new Product("Mouse", "Inalámbrico", new BigDecimal("99.99"), false, 0));
    }

    @Test
    void listProducts() throws Exception {
        mvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("Mouse")));
    }

    @Test
    void createAndGet() throws Exception {
        String body = "{"name":"Pad","description":"XL","price":39.99,"onOffer":true,"discount":5}";
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.onOffer", is(true)));

        Long id = repo.findAll().stream().filter(p -> p.getName().equals("Pad")).findFirst().get().getId();
        mvc.perform(get("/api/products/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Pad")));
    }

    @Test
    void updateAndDelete() throws Exception {
        Long id = repo.findAll().get(0).getId();
        String update = "{"name":"Mouse Gamer","description":"RGB","price":129.99,"onOffer":true,"discount":10}";

        mvc.perform(put("/api/products/" + id).contentType(MediaType.APPLICATION_JSON).content(update))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Mouse Gamer")))
                .andExpect(jsonPath("$.onOffer", is(true)));

        mvc.perform(delete("/api/products/" + id))
                .andExpect(status().isOk());

        mvc.perform(get("/api/products/" + id))
                .andExpect(status().is4xxClientError());
    }
}
