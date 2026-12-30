// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loanalgorithms.infrastructure.adapter.in.web;

import com.pragma.loanalgorithms.application.service.LoanRequestProcessingService;
import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * Adaptador de entrada HTTP. Su responsabilidad es traducir el contrato REST
 * al caso de uso de aplicación, sin incorporar reglas de validación,
 * duplicados, indexación ni cálculos de rendimiento.
 */
@RestController
@RequestMapping(path = "/api/v1/loan-requests", produces = MediaType.APPLICATION_JSON_VALUE)
public class LoanProcessingController {

    private final LoanRequestProcessingService processingService;

    public LoanProcessingController(LoanRequestProcessingService processingService) {
        this.processingService = Objects.requireNonNull(
                processingService, "El caso de uso de procesamiento es obligatorio.");
    }

    @PostMapping(path = "/baseline", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LoanRequestResult>> processBaseline(
            @RequestBody List<LoanRequest> requests) {
              throw new UnsupportedOperationException("TODO(reto): processBaseline");
            }

    @PostMapping(path = "/optimized", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LoanRequestResult>> processOptimized(
            @RequestBody List<LoanRequest> requests) {
              throw new UnsupportedOperationException("TODO(reto): processOptimized");
            }

    public ResponseEntity<List<LoanRequestResult>> baseline(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): baseline");
    }

    public ResponseEntity<List<LoanRequestResult>> optimized(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): optimized");
    }

    protected LoanRequestProcessingService processingService() {
        return processingService;
    }

    private static ResponseEntity<List<LoanRequestResult>> pendingImplementation() {
      throw new UnsupportedOperationException("TODO(reto): pendingImplementation");
    }
}