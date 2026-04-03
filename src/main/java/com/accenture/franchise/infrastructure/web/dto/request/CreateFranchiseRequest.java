package com.accenture.franchise.infrastructure.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateFranchiseRequest {

    @NotBlank(message = "Name is required")
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
