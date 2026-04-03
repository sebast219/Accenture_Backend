package com.accenture.franchise.infrastructure.persistence.mongo;

import com.accenture.franchise.infrastructure.persistence.document.ProductDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface MongoProductRepository extends ReactiveMongoRepository<ProductDocument, String> {
    
    // 🎯 Queries específicas para ProductDocument
    Flux<ProductDocument> findByBranchId(String branchId);
    Flux<ProductDocument> findByBranchIdOrderByStockDesc(String branchId);
    Mono<Long> countByBranchId(String branchId);
    Mono<Boolean> existsByBranchIdAndName(String branchId, String name);
}
