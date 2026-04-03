package com.accenture.franchise.infrastructure.web;

import com.accenture.franchise.domain.exception.BusinessException;
import com.accenture.franchise.domain.exception.DuplicateResourceException;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.infrastructure.web.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 404 - No encontrado
    @ExceptionHandler(ResourceNotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleNotFound(ResourceNotFoundException ex) {
        return Mono.just(ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse("RESOURCE_NOT_FOUND", ex.getMessage())));
    }

    // 400 - Error de negocio / validación
    @ExceptionHandler({BusinessException.class, IllegalArgumentException.class})
    public Mono<ResponseEntity<ErrorResponse>> handleBusiness(RuntimeException ex) {
        return Mono.just(ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponse("BAD_REQUEST", ex.getMessage())));
    }

    // 409 - Conflicto / duplicado
    @ExceptionHandler(DuplicateResourceException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleDuplicate(DuplicateResourceException ex) {
        return Mono.just(ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(new ErrorResponse("DUPLICATE_RESOURCE", ex.getMessage())));
    }

    // 400 - Errores de validación de @Valid
    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleValidation(WebExchangeBindException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .collect(Collectors.joining(", "));
        return Mono.just(ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponse("VALIDATION_ERROR", message)));
    }

    // 500 - Error inesperado (nunca exponer detalles internos)
    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGeneral(Exception ex) {
        return Mono.just(ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred")));
    }
}
