package com.accenture.franchise.domain.model;

import java.util.ArrayList;
import java.util.List;

// ✅ POJO PURO - Sin anotaciones de Spring
public class Branch {
    
    private String id;
    private String name;
    private String franchiseId;
    private List<Product> products;

    public Branch() {
        this.products = new ArrayList<>();
    }

    public Branch(String id, String name, String franchiseId) {
        this.id = id;
        this.name = name;
        this.franchiseId = franchiseId;
        this.products = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getFranchiseId() { return franchiseId; }
    public List<Product> getProducts() { return products; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setFranchiseId(String franchiseId) { this.franchiseId = franchiseId; }
    public void setProducts(List<Product> products) { this.products = products; }

    // Domain logic
    public void addProduct(Product product) {
        this.products.add(product);
    }

    public void removeProduct(String productId) {
        this.products.removeIf(p -> p.getId().equals(productId));
    }
}