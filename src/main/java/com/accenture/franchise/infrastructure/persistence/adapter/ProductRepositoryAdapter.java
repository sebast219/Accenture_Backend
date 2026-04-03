package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.ProductRepository;
import com.accenture.franchise.infrastructure.persistence.document.ProductDocument;
import com.accenture.franchise.infrastructure.persistence.mapper.ProductMapper;
import com.accenture.franchise.infrastructure.persistence.mongo.MongoProductRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

    private final MongoProductRepository mongoRepository;
    private final ProductMapper mapper;

    public ProductRepositoryAdapter(MongoProductRepository mongoRepository, ProductMapper mapper) {
        this.mongoRepository = mongoRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Product> save(Product product) {
        ProductDocument document = mapper.toDocument(product);
        return mongoRepository.save(document)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Product> findById(String id) {
        return mongoRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Product> findByBranchId(String branchId) {
        return mongoRepository.findByBranchId(branchId)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Product> findTopByBranchId(String branchId) {
        return mongoRepository.findByBranchIdOrderByStockDesc(branchId)
                .next()
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
}
