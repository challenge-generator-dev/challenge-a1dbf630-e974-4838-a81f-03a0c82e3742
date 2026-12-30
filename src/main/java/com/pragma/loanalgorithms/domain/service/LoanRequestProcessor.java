package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.model.ValidationResult;
import com.pragma.loanalgorithms.domain.port.LoanRequestValidator;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * Línea base deliberadamente sencilla para el procesamiento de solicitudes.
 *
 * Conserva los identificadores válidos en una lista enlazada y resuelve la
 * pertenencia con una búsqueda lineal. Esto produce una complejidad temporal
 * cuadrática en el peor caso, que sirve como punto de comparación para la
 * implementación optimizada con estructuras de hash.
 */
public final class LoanRequestProcessor {

    private static final String NULL_VALIDATION_RESULT =
            "El validador no devolvió un resultado para la solicitud.";
    private static final String MISSING_REQUEST_ID =
            "La solicitud fue reportada como válida pero no tiene un requestId utilizable.";

    private final LoanRequestValidator validator;

    public LoanRequestProcessor(LoanRequestValidator validator) {
        this.validator = Objects.requireNonNull(
                validator, "El validador de solicitudes no puede ser nulo.");
    }

    /**
     * Procesa el lote completo sin modificar la lista recibida.
     *
     * El resultado contiene exactamente un elemento por posición de entrada,
     * conserva el orden original y nunca incluye referencias nulas.
     */
    public List<LoanRequestResult> processRequests(List<LoanRequest> requests) {
        Objects.requireNonNull(requests, "El lote de solicitudes no puede ser nulo.");

        LinkedList<String> seenRequestIds = new LinkedList<>();
        return requests.stream()
                .map(request -> processOne(request, seenRequestIds))
                .toList();
    }

    /**
     * Sobrecarga de conveniencia para ejecutar la línea base con un validador
     * puntual sin compartir estado entre corridas.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, LoanRequestValidator requestValidator) {
        return new LoanRequestProcessor(requestValidator).processRequests(requests);
    }

    /**
     * Alias breve para consumidores que nombran la operación como proceso.
     */
    public List<LoanRequestResult> process(List<LoanRequest> requests) {
        return processRequests(requests);
    }

    private LoanRequestResult processOne(LoanRequest request, List<String> seenRequestIds) {
        String requestId = request == null ? null : request.requestId();
        ValidationResult validation = validator.validate(request);

        if (validation == null) {
            return LoanRequestResult.invalid(requestId, NULL_VALIDATION_RESULT);
        }
        if (!validation.valid()) {
            return LoanRequestResult.invalid(requestId, validation.violations());
        }
        if (request == null || !request.isEligibleForDuplicateDetection()) {
            return LoanRequestResult.invalid(requestId, MISSING_REQUEST_ID);
        }

        String validRequestId = request.requestId();
        if (containsLinearly(seenRequestIds, validRequestId)) {
            return LoanRequestResult.duplicate(validRequestId);
        }

        seenRequestIds.add(validRequestId);
        return LoanRequestResult.accepted(validRequestId);
    }

    /**
     * Búsqueda lineal explícita: es la operación que hace visible el costo
     * cuadrático de la línea base cuando el lote crece.
     */
    private boolean containsLinearly(List<String> seenRequestIds, String requestId) {
        for (String seenRequestId : seenRequestIds) {
            if (seenRequestId.equals(requestId)) {
                return true;
            }
        }
        return false;
    }
}