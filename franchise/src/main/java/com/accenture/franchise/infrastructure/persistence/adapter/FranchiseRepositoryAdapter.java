package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import com.accenture.franchise.infrastructure.persistence.mongo.MongoFranchiseRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FranchiseRepositoryAdapter implements FranchiseRepository {

    private final MongoFranchiseRepository mongoRepository;

    public FranchiseRepositoryAdapter(MongoFranchiseRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return mongoRepository.save(franchise);
    }

    @Override
    public Mono<Franchise> findById(String id) {
        return mongoRepository.findById(id);
    }

    @Override
    public Flux<Franchise> findAll() {
        return mongoRepository.findAll();
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
}
