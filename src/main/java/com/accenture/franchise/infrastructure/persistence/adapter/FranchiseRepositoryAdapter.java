package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import com.accenture.franchise.infrastructure.persistence.document.FranchiseDocument;
import com.accenture.franchise.infrastructure.persistence.mapper.FranchiseMapper;
import com.accenture.franchise.infrastructure.persistence.mongo.MongoFranchiseRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FranchiseRepositoryAdapter implements FranchiseRepository {

    private final MongoFranchiseRepository mongoRepository;
    private final FranchiseMapper mapper;

    public FranchiseRepositoryAdapter(MongoFranchiseRepository mongoRepository, FranchiseMapper mapper) {
        this.mongoRepository = mongoRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Franchise> save(Franchise franchise) {
        FranchiseDocument document = mapper.toDocument(franchise);
        return mongoRepository.save(document).map(mapper::toDomain);
    }

    @Override
    public Mono<Franchise> findById(String id) {
        return mongoRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Flux<Franchise> findAll() {
        return mongoRepository.findAll().map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
}
