package com.accenture.franchise.infrastructure.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateBranchRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "FranchiseId is required")
    private String franchiseId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFranchiseId() { return franchiseId; }
    public void setFranchiseId(String franchiseId) { this.franchiseId = franchiseId; }
}
