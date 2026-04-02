package com.accenture.franchise.domain.usecase;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BranchUseCaseTest {

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private BranchUseCase branchUseCase;

    private Branch branch;
    private Product product;

    @BeforeEach
    void setUp() {
        branch = new Branch("1", "Test Branch", "1");
        product = new Product("1", "Test Product", "1", 100);
    }

    @Test
    void createBranch_ShouldReturnSavedBranch() {
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));

        StepVerifier.create(branchUseCase.createBranch(branch))
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    void getBranchById_ShouldReturnBranch() {
        when(branchRepository.findById("1")).thenReturn(Mono.just(branch));

        StepVerifier.create(branchUseCase.getBranchById("1"))
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    void getBranchesByFranchise_ShouldReturnBranches() {
        when(branchRepository.findByFranchiseId("1")).thenReturn(Flux.just(branch));

        StepVerifier.create(branchUseCase.getBranchesByFranchise("1"))
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    void updateName_ShouldUpdateBranchName() {
        Branch updatedBranch = new Branch("1", "Updated Name", "1");
        when(branchRepository.findById("1")).thenReturn(Mono.just(branch));
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(updatedBranch));

        StepVerifier.create(branchUseCase.updateName("1", "Updated Name"))
                .expectNext(updatedBranch)
                .verifyComplete();
    }

    @Test
    void addProduct_ShouldAddProductToBranch() {
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(product));

        StepVerifier.create(branchUseCase.addProduct("1", product))
                .expectNext(product)
                .verifyComplete();
    }

    @Test
    void deleteProduct_ShouldDeleteProductFromBranch() {
        when(productRepository.findById("1")).thenReturn(Mono.just(product));
        when(productRepository.deleteById("1")).thenReturn(Mono.empty());

        StepVerifier.create(branchUseCase.deleteProduct("1", "1"))
                .verifyComplete();
    }

    @Test
    void deleteProduct_ShouldNotDeleteIfBranchMismatch() {
        Product productFromOtherBranch = new Product("1", "Other Product", "2", 50);
        when(productRepository.findById("1")).thenReturn(Mono.just(productFromOtherBranch));

        StepVerifier.create(branchUseCase.deleteProduct("1", "1"))
                .expectError(com.accenture.franchise.domain.exception.ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void deleteBranch_ShouldDeleteBranch() {
        when(branchRepository.deleteById("1")).thenReturn(Mono.empty());

        StepVerifier.create(branchUseCase.deleteBranch("1"))
                .verifyComplete();
    }
}
