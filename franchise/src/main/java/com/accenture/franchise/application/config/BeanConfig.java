package com.accenture.franchise.application.config;

import com.accenture.franchise.domain.repository.FranchiseRepository;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.ProductRepository;
import com.accenture.franchise.domain.usecase.FranchiseUseCase;
import com.accenture.franchise.domain.usecase.BranchUseCase;
import com.accenture.franchise.domain.usecase.ProductUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public FranchiseUseCase franchiseUseCase(FranchiseRepository franchiseRepository, BranchRepository branchRepository, ProductRepository productRepository) {
        return new FranchiseUseCase(franchiseRepository, branchRepository, productRepository);
    }

    @Bean
    public BranchUseCase branchUseCase(BranchRepository branchRepository, ProductRepository productRepository) {
        return new BranchUseCase(branchRepository, productRepository);
    }

    @Bean
    public ProductUseCase productUseCase(ProductRepository productRepository, BranchRepository branchRepository) {
        return new ProductUseCase(productRepository, branchRepository);
    }
}
