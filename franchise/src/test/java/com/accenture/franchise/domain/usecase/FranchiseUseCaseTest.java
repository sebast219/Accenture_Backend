package com.accenture.franchise.domain.usecase;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.ProductRepository;
import com.accenture.franchise.infrastructure.web.dto.response.TopProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;
import java.util.Comparator;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranchiseUseCaseTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private FranchiseUseCase franchiseUseCase;

    private Franchise franchise;
    private Branch branch;
    private Product product;

    @BeforeEach
    void setUp() {
        franchise = new Franchise("1", "Test Franchise", new ArrayList<>());
        branch = new Branch("1", "Test Branch", "1");
        product = new Product("1", "Test Product", "1", 100);
    }

    @Test
    void createFranchise_ShouldReturnSavedFranchise() {
        when(franchiseRepository.save(any(Franchise.class))).thenReturn(Mono.just(franchise));

        StepVerifier.create(franchiseUseCase.createFranchise(franchise))
                .expectNext(franchise)
                .verifyComplete();
    }

    @Test
    void getFranchiseById_ShouldReturnFranchise() {
        when(franchiseRepository.findById("1")).thenReturn(Mono.just(franchise));

        StepVerifier.create(franchiseUseCase.getFranchiseById("1"))
                .expectNext(franchise)
                .verifyComplete();
    }

    @Test
    void getAllFranchises_ShouldReturnAllFranchises() {
        when(franchiseRepository.findAll()).thenReturn(Flux.just(franchise));

        StepVerifier.create(franchiseUseCase.getAllFranchises())
                .expectNext(franchise)
                .verifyComplete();
    }

    @Test
    void updateName_ShouldUpdateFranchiseName() {
        Franchise updatedFranchise = new Franchise("1", "Updated Name", new ArrayList<>());
        when(franchiseRepository.findById("1")).thenReturn(Mono.just(franchise));
        when(franchiseRepository.save(any(Franchise.class))).thenReturn(Mono.just(updatedFranchise));

        StepVerifier.create(franchiseUseCase.updateName("1", "Updated Name"))
                .expectNext(updatedFranchise)
                .verifyComplete();
    }

    @Test
    void addBranch_ShouldAddBranchToFranchise() {
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));

        StepVerifier.create(franchiseUseCase.addBranch("1", branch))
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    void getTopProducts_ShouldReturnTopProductsPerBranch() {
        Product product2 = new Product("2", "Product 2", "1", 50);
        Product product3 = new Product("3", "Product 3", "1", 75);
        
        when(branchRepository.findByFranchiseId("1")).thenReturn(Flux.just(branch));
        when(productRepository.findByBranchId("1")).thenReturn(Flux.just(product2, product3, product));

        TopProductResponse expectedResponse = new TopProductResponse(
                "1", "Test Branch", "1", "Test Product", 100
        );

        StepVerifier.create(franchiseUseCase.getTopProducts("1"))
                .expectNext(expectedResponse)
                .verifyComplete();
    }

    @Test
    void deleteFranchise_ShouldDeleteFranchise() {
        when(franchiseRepository.deleteById("1")).thenReturn(Mono.empty());

        StepVerifier.create(franchiseUseCase.deleteFranchise("1"))
                .verifyComplete();
    }
}
