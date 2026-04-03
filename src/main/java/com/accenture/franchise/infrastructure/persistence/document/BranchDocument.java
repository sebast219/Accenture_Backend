package com.accenture.franchise.infrastructure.persistence.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

// 🎯 PERSISTENCE DOCUMENT - Con anotaciones de Spring
@Document(collection = "branches")
public class BranchDocument {
    
    @Id
    private String id;
    private String name;
    private String franchiseId;
    private List<String> productIds;  // Solo IDs, no objetos anidados

    public BranchDocument() {}

    public BranchDocument(String id, String name, String franchiseId, List<String> productIds) {
        this.id = id;
        this.name = name;
        this.franchiseId = franchiseId;
        this.productIds = productIds;
    }

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getFranchiseId() { return franchiseId; }
    public void setFranchiseId(String franchiseId) { this.franchiseId = franchiseId; }
    
    public List<String> getProductIds() { return productIds; }
    public void setProductIds(List<String> productIds) { this.productIds = productIds; }

    @Override
    public String toString() {
        return "BranchDocument{id='" + id + "', name='" + name + "', franchiseId='" + 
               franchiseId + "', productCount=" + (productIds != null ? productIds.size() : 0) + "}";
    }
}
