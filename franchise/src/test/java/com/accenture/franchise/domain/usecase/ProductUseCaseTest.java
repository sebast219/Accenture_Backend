package com.accenture.franchise.domain.usecase;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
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

import java.util.Comparator;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private BranchRepository branchRepository;

    @InjectMocks
    private ProductUseCase productUseCase;

    private Product product;
    private Branch branch;

    @BeforeEach
    void setUp() {
        branch = new Branch("1", "Test Branch", "1");
        product = new Product("1", "Test Product", "1", 100);
    }

    @Test
    void createProduct_ShouldReturnSavedProduct() {
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(product));

        StepVerifier.create(productUseCase.createProduct(product))
                .expectNext(product)
                .verifyComplete();
    }

    @Test
    void getProductById_ShouldReturnProduct() {
        when(productRepository.findById("1")).thenReturn(Mono.just(product));

        StepVerifier.create(productUseCase.getProductById("1"))
                .expectNext(product)
                .verifyComplete();
    }

    @Test
    void getProductsByBranch_ShouldReturnProducts() {
        when(productRepository.findByBranchId("1")).thenReturn(Flux.just(product));

        StepVerifier.create(productUseCase.getProductsByBranch("1"))
                .expectNext(product)
                .verifyComplete();
    }

    @Test
    void updateName_ShouldUpdateProductName() {
        Product updatedProduct = new Product("1", "Updated Name", "1", 100);
        when(productRepository.findById("1")).thenReturn(Mono.just(product));
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(updatedProduct));

        StepVerifier.create(productUseCase.updateName("1", "Updated Name"))
                .expectNext(updatedProduct)
                .verifyComplete();
    }

    @Test
    void updateStock_ShouldUpdateProductStock() {
        Product updatedProduct = new Product("1", "Test Product", "1", 200);
        when(productRepository.findById("1")).thenReturn(Mono.just(product));
        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(updatedProduct));

        StepVerifier.create(productUseCase.updateStock("1", 200))
                .expectNext(updatedProduct)
                .verifyComplete();
    }

    @Test
    void getTopProductsPerBranch_ShouldReturnTopProducts() {
        Product product2 = new Product("2", "Product 2", "1", 50);
        Product product3 = new Product("3", "Product 3", "1", 75);
        
        when(branchRepository.findByFranchiseId("1")).thenReturn(Flux.just(branch));
        when(productRepository.findByBranchId("1")).thenReturn(Flux.just(product2, product3, product));

        TopProductResponse expectedResponse = new TopProductResponse(
                "1", "Test Branch", "1", "Test Product", 100
        );

        StepVerifier.create(productUseCase.getTopProductsPerBranch("1"))
                .expectNext(expectedResponse)
                .verifyComplete();
    }

    @Test
    void deleteProduct_ShouldDeleteProduct() {
        when(productRepository.deleteById("1")).thenReturn(Mono.empty());

        StepVerifier.create(productUseCase.deleteProduct("1"))
                .verifyComplete();
    }
}
