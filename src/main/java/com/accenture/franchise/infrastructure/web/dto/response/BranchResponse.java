package com.accenture.franchise.infrastructure.web.dto.response;

import java.util.List;

public class BranchResponse {
    private String id;
    private String name;
    private String franchiseId;
    private List<ProductResponse> products;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFranchiseId() { return franchiseId; }
    public void setFranchiseId(String franchiseId) { this.franchiseId = franchiseId; }

    public List<ProductResponse> getProducts() { return products; }
    public void setProducts(List<ProductResponse> products) { this.products = products; }
}
