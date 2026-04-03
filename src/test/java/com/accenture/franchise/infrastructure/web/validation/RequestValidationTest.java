package com.accenture.franchise.infrastructure.web.validation;

import com.accenture.franchise.infrastructure.web.dto.request.CreateProductRequest;
import com.accenture.franchise.infrastructure.web.dto.request.UpdateNameRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RequestValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void createProductRequest_ShouldFail_WhenNameOrBranchIdAreBlankAndStockNegative() {
        CreateProductRequest request = new CreateProductRequest();
        request.setName(" ");
        request.setBranchId("");
        request.setStock(-1);

        Set<ConstraintViolation<CreateProductRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
    }

    @Test
    void updateNameRequest_ShouldFail_WhenNameIsBlank() {
        UpdateNameRequest request = new UpdateNameRequest();
        request.setName(" ");

        Set<ConstraintViolation<UpdateNameRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
    }

    @Test
    void createProductRequest_ShouldPass_WhenPayloadIsValid() {
        CreateProductRequest request = new CreateProductRequest();
        request.setName("Big Mac");
        request.setBranchId("branch-1");
        request.setStock(10);

        Set<ConstraintViolation<CreateProductRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }
}
