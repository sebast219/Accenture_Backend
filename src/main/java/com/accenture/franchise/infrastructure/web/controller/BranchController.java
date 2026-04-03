package com.accenture.franchise.infrastructure.web.controller;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.usecase.BranchUseCase;
import com.accenture.franchise.infrastructure.web.dto.request.CreateBranchRequest;
import com.accenture.franchise.infrastructure.web.dto.request.UpdateNameRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchUseCase branchUseCase;

    public BranchController(BranchUseCase branchUseCase) {
        this.branchUseCase = branchUseCase;
    }

    @PostMapping
    public Mono<Branch> create(@Valid @RequestBody CreateBranchRequest dto) {
        Branch branch = new Branch();
        branch.setName(dto.getName());
        branch.setFranchiseId(dto.getFranchiseId());
        return branchUseCase.createBranch(branch);
    }

    @GetMapping("/{id}")
    public Mono<Branch> getById(@PathVariable String id) {
        return branchUseCase.getBranchById(id);
    }

    @GetMapping("/franchise/{franchiseId}")
    public Flux<Branch> getByFranchise(@PathVariable String franchiseId) {
        return branchUseCase.getBranchesByFranchise(franchiseId);
    }

    @PostMapping("/{id}/products")
    public Mono<Product> addProduct(@PathVariable String id, @RequestBody Product product) {
        return branchUseCase.addProduct(id, product);
    }

    @DeleteMapping("/{branchId}/products/{productId}")
    public Mono<Void> deleteProduct(@PathVariable String branchId, @PathVariable String productId) {
        return branchUseCase.deleteProduct(branchId, productId);
    }

    @PutMapping("/{id}/name")
    public Mono<Branch> updateName(@PathVariable String id, @Valid @RequestBody UpdateNameRequest dto) {
        return branchUseCase.updateName(id, dto.getName());
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return branchUseCase.deleteBranch(id);
    }
}
