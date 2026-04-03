package com.accenture.franchise.infrastructure.persistence.adapter;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.infrastructure.persistence.document.BranchDocument;
import com.accenture.franchise.infrastructure.persistence.mapper.BranchMapper;
import com.accenture.franchise.infrastructure.persistence.mongo.MongoBranchRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class BranchRepositoryAdapter implements BranchRepository {

    private final MongoBranchRepository mongoRepository;
    private final BranchMapper mapper;

    public BranchRepositoryAdapter(MongoBranchRepository mongoRepository, BranchMapper mapper) {
        this.mongoRepository = mongoRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Branch> save(Branch branch) {
        BranchDocument document = mapper.toDocument(branch);
        return mongoRepository.save(document)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Branch> findById(String id) {
        return mongoRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Branch> findByFranchiseId(String franchiseId) {
        return mongoRepository.findByFranchiseId(franchiseId)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
}
