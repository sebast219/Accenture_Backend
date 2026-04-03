package com.accenture.franchise.infrastructure.persistence.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

// 🎯 PERSISTENCE DOCUMENT - Con anotaciones de Spring
@Document(collection = "franchises")
public class FranchiseDocument {
    
    @Id
    private String id;
    private String name;
    private List<String> branchIds;  // Solo IDs, no objetos anidados

    public FranchiseDocument() {}

    public FranchiseDocument(String id, String name, List<String> branchIds) {
        this.id = id;
        this.name = name;
        this.branchIds = branchIds;
    }

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<String> getBranchIds() { return branchIds; }
    public void setBranchIds(List<String> branchIds) { this.branchIds = branchIds; }

    @Override
    public String toString() {
        return "FranchiseDocument{id='" + id + "', name='" + name + "', branchCount=" + 
               (branchIds != null ? branchIds.size() : 0) + "}";
    }
}
