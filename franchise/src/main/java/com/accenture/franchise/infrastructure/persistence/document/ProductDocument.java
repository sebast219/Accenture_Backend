package com.accenture.franchise.infrastructure.persistence.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// 🎯 PERSISTENCE DOCUMENT - Con anotaciones de Spring
@Document(collection = "products")
public class ProductDocument {
    
    @Id
    private String id;
    private String name;
    private String branchId;
    private Integer stock;

    public ProductDocument() {}

    public ProductDocument(String id, String name, String branchId, Integer stock) {
        this.id = id;
        this.name = name;
        this.branchId = branchId;
        this.stock = stock;
    }

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getBranchId() { return branchId; }
    public void setBranchId(String branchId) { this.branchId = branchId; }
    
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "ProductDocument{id='" + id + "', name='" + name + 
               "', branchId='" + branchId + "', stock=" + stock + "}";
    }
}
