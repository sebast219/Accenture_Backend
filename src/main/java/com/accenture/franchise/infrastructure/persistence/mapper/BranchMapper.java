package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.infrastructure.persistence.document.BranchDocument;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BranchMapper {

    // 🎯 Domain → Document
    public BranchDocument toDocument(Branch domain) {
        if (domain == null) return null;
        
        BranchDocument document = new BranchDocument();
        document.setId(domain.getId());
        document.setName(domain.getName());
        document.setFranchiseId(domain.getFranchiseId());
        
        // Convertir Product objects a IDs
        List<String> productIds = domain.getProducts().stream()
                .map(Product::getId)
                .collect(Collectors.toList());
        
        document.setProductIds(productIds);
        return document;
    }

    // 🎯 Document → Domain
    public Branch toDomain(BranchDocument document) {
        if (document == null) return null;
        
        Branch branch = new Branch();
        branch.setId(document.getId());
        branch.setName(document.getName());
        branch.setFranchiseId(document.getFranchiseId());
        
        // Nota: Los productos se cargan por separado para evitar N+1 queries
        // branch.setProducts(productRepository.findByBranchId(document.getId()));
        
        return branch;
    }

    // 🎯 Lista Domain → Lista Document
    public List<BranchDocument> toDocumentList(List<Branch> domains) {
        return domains.stream()
                .map(this::toDocument)
                .collect(Collectors.toList());
    }

    // 🎯 Lista Document → Lista Domain
    public List<Branch> toDomainList(List<BranchDocument> documents) {
        return documents.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
}
