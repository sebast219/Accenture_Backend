package com.accenture.franchise.infrastructure.web.dto.response;

import java.util.List;

public class FranchiseResponse {
    private String id;
    private String name;
    private List<BranchResponse> branches;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<BranchResponse> getBranches() { return branches; }
    public void setBranches(List<BranchResponse> branches) { this.branches = branches; }
}
