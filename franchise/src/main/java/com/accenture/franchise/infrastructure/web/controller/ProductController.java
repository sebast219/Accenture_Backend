package com.accenture.franchise.infrastructure.web.controller;

import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.usecase.ProductUseCase;
import com.accenture.franchise.infrastructure.web.dto.request.CreateProductRequest;
import com.accenture.franchise.infrastructure.web.dto.request.UpdateNameRequest;
import com.accenture.franchise.infrastructure.web.dto.request.UpdateStockRequest;
import com.accenture.franchise.infrastructure.web.dto.response.TopProductResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductUseCase productUseCase;

    public ProductController(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }

    @PostMapping
    public Mono<Product> create(@RequestBody CreateProductRequest dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setStock(dto.getStock());
        product.setBranchId(dto.getBranchId());
        return productUseCase.createProduct(product);
    }

    @GetMapping("/{id}")
    public Mono<Product> getById(@PathVariable String id) {
        return productUseCase.getProductById(id);
    }

    @GetMapping("/branch/{branchId}")
    public Flux<Product> getByBranch(@PathVariable String branchId) {
        return productUseCase.getProductsByBranch(branchId);
    }

    @PutMapping("/{id}/name")
    public Mono<Product> updateName(@PathVariable String id, @RequestBody UpdateNameRequest dto) {
        return productUseCase.updateName(id, dto.getName());
    }

    @PatchMapping("/{id}/stock")
    public Mono<Product> updateStock(@PathVariable String id, @RequestBody UpdateStockRequest dto) {
        return productUseCase.updateStock(id, dto.getStock());
    }

    @GetMapping("/franchise/{franchiseId}/top-products")
    public Flux<TopProductResponse> getTopProducts(@PathVariable String franchiseId) {
        return productUseCase.getTopProductsPerBranch(franchiseId);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return productUseCase.deleteProduct(id);
    }
}
