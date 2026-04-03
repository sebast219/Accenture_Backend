package com.accenture.franchise.infrastructure.persistence.mapper;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.infrastructure.persistence.document.FranchiseDocument;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FranchiseMapper {

    // 🎯 Domain → Document
    public FranchiseDocument toDocument(Franchise domain) {
        if (domain == null) return null;
        
        FranchiseDocument document = new FranchiseDocument();
        document.setId(domain.getId());
        document.setName(domain.getName());
        
        // Convertir Branch objects a IDs
        List<String> branchIds = domain.getBranches().stream()
                .map(Branch::getId)
                .collect(Collectors.toList());
        
        document.setBranchIds(branchIds);
        return document;
    }

    // 🎯 Document → Domain
    public Franchise toDomain(FranchiseDocument document) {
        if (document == null) return null;
        
        Franchise franchise = new Franchise();
        franchise.setId(document.getId());
        franchise.setName(document.getName());
        
        // Nota: Las branches se cargan por separado para evitar N+1 queries
        // franchise.setBranches(branchRepository.findByFranchiseId(document.getId()));
        
        return franchise;
    }

    // 🎯 Lista Domain → Lista Document
    public List<FranchiseDocument> toDocumentList(List<Franchise> domains) {
        return domains.stream()
                .map(this::toDocument)
                .collect(Collectors.toList());
    }

    // 🎯 Lista Document → Lista Domain
    public List<Franchise> toDomainList(List<FranchiseDocument> documents) {
        return documents.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
}
