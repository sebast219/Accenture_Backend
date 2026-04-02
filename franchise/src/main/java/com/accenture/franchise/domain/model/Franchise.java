package com.accenture.franchise.domain.model;

import java.util.ArrayList;
import java.util.List;

// ✅ MODELO PURO - Sin anotaciones de Spring
public class Franchise {

    private String id;
    private String name;
    private List<Branch> branches;

    public Franchise() {
        this.branches = new ArrayList<>();
    }

    public Franchise(String id, String name, List<Branch> branches) {
        this.id = id;
        this.name = name;
        this.branches = branches;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Branch> getBranches() { return branches; }
    public void setBranches(List<Branch> branches) { this.branches = branches; }

    // 🎯 Domain Logic
    public void addBranch(Branch branch) {
        if (branch != null) {
            this.branches.add(branch);
        }
    }

    public void removeBranch(String branchId) {
        this.branches.removeIf(branch -> branch.getId().equals(branchId));
    }

    public int getBranchCount() {
        return branches.size();
    }

    @Override
    public String toString() {
        return "Franchise{id='" + id + "', name='" + name + "', branchCount=" + branches.size() + "}";
    }
}
