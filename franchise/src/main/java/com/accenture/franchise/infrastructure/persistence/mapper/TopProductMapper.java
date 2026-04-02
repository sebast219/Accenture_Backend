package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.infrastructure.web.dto.response.TopProductResponse;
import org.springframework.stereotype.Component;

import java.util.Comparator;

@Component
public class TopProductMapper {

    // 🎯 Domain → Response DTO (en infrastructure layer)
    public TopProductResponse toResponse(Product product, String branchId, String branchName) {
        if (product == null) return null;
        
        TopProductResponse response = new TopProductResponse();
        response.setBranchId(branchId);
        response.setBranchName(branchName);
        response.setProductId(product.getId());
        response.setProductName(product.getName());
        response.setStock(product.getStock());
        
        return response;
    }
}
