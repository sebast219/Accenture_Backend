package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.TopProduct;
import com.accenture.franchise.infrastructure.web.dto.response.TopProductResponse;
import org.springframework.stereotype.Component;

@Component
public class TopProductMapper {

    public TopProductResponse toResponse(TopProduct topProduct) {
        if (topProduct == null) return null;

        TopProductResponse response = new TopProductResponse();
        response.setBranchId(topProduct.getBranchId());
        response.setBranchName(topProduct.getBranchName());
        response.setProductId(topProduct.getProductId());
        response.setProductName(topProduct.getProductName());
        response.setStock(topProduct.getStock());

        return response;
    }
}
