package com.accenture.franchise.infrastructure.web.dto.request;

import jakarta.validation.constraints.Min;

public class UpdateStockRequest {

    @Min(value = 0, message = "Stock must be >= 0")
    private int stock;

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
