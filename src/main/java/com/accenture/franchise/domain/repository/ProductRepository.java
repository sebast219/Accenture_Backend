package com.accenture.franchise.domain.repository;

import com.accenture.franchise.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepository {
    Mono<Product> save(Product product);
    Mono<Product> findById(String id);
    Flux<Product> findByBranchId(String branchId);
    Mono<Product> findTopByBranchId(String branchId);
    Mono<Void> deleteById(String id);
}
