package com.accenture.franchise.infrastructure.persistence.mongo;

import com.accenture.franchise.domain.model.Franchise;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoFranchiseRepository extends ReactiveMongoRepository<Franchise, String> {
}
