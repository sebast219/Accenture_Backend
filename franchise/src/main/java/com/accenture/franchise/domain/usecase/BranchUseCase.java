package com.accenture.franchise.domain.usecase;

import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.ProductRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class BranchUseCase {

    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    public BranchUseCase(BranchRepository branchRepository, ProductRepository productRepository) {
        this.branchRepository = branchRepository;
        this.productRepository = productRepository;
    }

    public Mono<Branch> createBranch(Branch branch) {
        return branchRepository.save(branch);
    }

    public Mono<Branch> getBranchById(String id) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Branch not found with id: " + id)));
    }

    public Flux<Branch> getBranchesByFranchise(String franchiseId) {
        return branchRepository.findByFranchiseId(franchiseId);
    }

    public Mono<Branch> updateName(String id, String newName) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Branch not found with id: " + id)))
                .flatMap(branch -> {
                    branch.setName(newName);
                    return branchRepository.save(branch);
                });
    }

    public Mono<Product> addProduct(String branchId, Product product) {
        product.setBranchId(branchId);
        return productRepository.save(product);
    }

    public Mono<Void> deleteProduct(String branchId, String productId) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found with id: " + productId)))
                .filter(product -> product.getBranchId().equals(branchId))
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product does not belong to branch: " + branchId)))
                .flatMap(product -> productRepository.deleteById(productId));
    }

    public Mono<Void> deleteBranch(String id) {
        return branchRepository.deleteById(id);
    }
}
