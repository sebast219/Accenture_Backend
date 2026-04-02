package com.accenture.franchise.domain.model;

// ✅ POJO PURO - Sin anotaciones de Spring
public class Product {
    
    private String id;
    private String name;
    private String branchId;
    private Integer stock;

    public Product() {}

    public Product(String id, String name, String branchId, Integer stock) {
        this.id = id;
        this.name = name;
        this.branchId = branchId;
        this.stock = stock;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getBranchId() { return branchId; }
    public Integer getStock() { return stock; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setBranchId(String branchId) { this.branchId = branchId; }
    public void setStock(Integer stock) { this.stock = stock; }

    // Domain logic
    public void updateStock(Integer newStock) {
        if (newStock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.stock = newStock;
    }

    public boolean hasStock() {
        return this.stock != null && this.stock > 0;
    }
}