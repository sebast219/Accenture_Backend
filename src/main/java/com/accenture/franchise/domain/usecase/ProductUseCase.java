package com.accenture.franchise.domain.usecase;

import com.accenture.franchise.domain.exception.BusinessException;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.model.TopProduct;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.ProductRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ProductUseCase {

    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;

    public ProductUseCase(ProductRepository productRepository, BranchRepository branchRepository) {
        this.productRepository = productRepository;
        this.branchRepository = branchRepository;
    }

    public Mono<Product> createProduct(Product product) {
        return productRepository.save(product);
    }

    public Mono<Product> getProductById(String id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found with id: " + id)));
    }

    public Flux<Product> getProductsByBranch(String branchId) {
        return productRepository.findByBranchId(branchId);
    }

    public Mono<Product> updateName(String id, String newName) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found with id: " + id)))
                .flatMap(product -> {
                    product.setName(newName);
                    return productRepository.save(product);
                });
    }

    public Mono<Product> updateStock(String id, int newStock) {
        if (newStock < 0) {
            return Mono.error(new BusinessException("Stock cannot be negative"));
        }
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found with id: " + id)))
                .flatMap(product -> {
                    product.setStock(newStock);
                    return productRepository.save(product);
                });
    }

    public Flux<TopProduct> getTopProductsPerBranch(String franchiseId) {
        return branchRepository.findByFranchiseId(franchiseId)
                .flatMap(branch -> productRepository.findTopByBranchId(branch.getId())
                        .map(product -> new TopProduct(
                                branch.getId(),
                                branch.getName(),
                                product.getId(),
                                product.getName(),
                                product.getStock()
                        ))
                );
    }

    public Mono<Void> deleteProduct(String id) {
        return productRepository.deleteById(id);
    }
}
