package com.accenture.franchise.domain.model;

import java.util.Objects;

public class TopProduct {
    private String branchId;
    private String branchName;
    private String productId;
    private String productName;
    private int stock;

    public TopProduct() {}

    public TopProduct(String branchId, String branchName, String productId, String productName, int stock) {
        this.branchId = branchId;
        this.branchName = branchName;
        this.productId = productId;
        this.productName = productName;
        this.stock = stock;
    }

    public String getBranchId() { return branchId; }
    public void setBranchId(String branchId) { this.branchId = branchId; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TopProduct that = (TopProduct) o;
        return stock == that.stock &&
                Objects.equals(branchId, that.branchId) &&
                Objects.equals(branchName, that.branchName) &&
                Objects.equals(productId, that.productId) &&
                Objects.equals(productName, that.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branchId, branchName, productId, productName, stock);
    }
}
