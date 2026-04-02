package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.infrastructure.persistence.document.ProductDocument;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapper {

    // 🎯 Domain → Document
    public ProductDocument toDocument(Product domain) {
        if (domain == null) return null;
        
        ProductDocument document = new ProductDocument();
        document.setId(domain.getId());
        document.setName(domain.getName());
        document.setBranchId(domain.getBranchId());
        document.setStock(domain.getStock());
        
        return document;
    }

    // 🎯 Document → Domain
    public Product toDomain(ProductDocument document) {
        if (document == null) return null;
        
        Product product = new Product();
        product.setId(document.getId());
        product.setName(document.getName());
        product.setBranchId(document.getBranchId());
        product.setStock(document.getStock());
        
        return product;
    }

    // 🎯 Lista Domain → Lista Document
    public List<ProductDocument> toDocumentList(List<Product> domains) {
        return domains.stream()
                .map(this::toDocument)
                .collect(Collectors.toList());
    }

    // 🎯 Lista Document → Lista Domain
    public List<Product> toDomainList(List<ProductDocument> documents) {
        return documents.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
}
