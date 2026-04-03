package com.accenture.franchise.infrastructure.persistence.mongo;

import com.accenture.franchise.infrastructure.persistence.document.BranchDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface MongoBranchRepository extends ReactiveMongoRepository<BranchDocument, String> {
    
    Flux<BranchDocument> findByFranchiseId(String franchiseId);
    Mono<Long> countByFranchiseId(String franchiseId);
    Mono<Boolean> existsByFranchiseIdAndName(String franchiseId, String name);
}
