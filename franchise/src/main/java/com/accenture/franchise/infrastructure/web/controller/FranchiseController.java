package com.accenture.franchise.infrastructure.web.controller;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.usecase.FranchiseUseCase;
import com.accenture.franchise.infrastructure.web.dto.request.CreateFranchiseRequest;
import com.accenture.franchise.infrastructure.web.dto.request.UpdateNameRequest;
import com.accenture.franchise.infrastructure.web.dto.response.TopProductResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/franchises")
public class FranchiseController {

    private final FranchiseUseCase franchiseUseCase;

    public FranchiseController(FranchiseUseCase franchiseUseCase) {
        this.franchiseUseCase = franchiseUseCase;
    }

    @PostMapping
    public Mono<Franchise> create(@RequestBody CreateFranchiseRequest dto) {
        Franchise franchise = new Franchise();
        franchise.setName(dto.getName());
        return franchiseUseCase.createFranchise(franchise);
    }

    @GetMapping("/{id}")
    public Mono<Franchise> getById(@PathVariable String id) {
        return franchiseUseCase.getFranchiseById(id);
    }

    @GetMapping
    public Flux<Franchise> getAll() {
        return franchiseUseCase.getAllFranchises();
    }

    @PostMapping("/{id}/branches")
    public Mono<Branch> addBranch(@PathVariable String id, @RequestBody Branch branch) {
        return franchiseUseCase.addBranch(id, branch);
    }

    @GetMapping("/{id}/top-products")
    public Flux<TopProductResponse> getTopProducts(@PathVariable String id) {
        return franchiseUseCase.getTopProducts(id);
    }

    @PutMapping("/{id}/name")
    public Mono<Franchise> updateName(@PathVariable String id, @RequestBody UpdateNameRequest dto) {
        return franchiseUseCase.updateName(id, dto.getName());
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id) {
        return franchiseUseCase.deleteFranchise(id);
    }
}
