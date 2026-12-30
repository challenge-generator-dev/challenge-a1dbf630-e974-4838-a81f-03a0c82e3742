package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.model.ValidationResult;
import com.pragma.loanalgorithms.domain.port.LoanRequestValidator;
import com.pragma.loanalgorithms.domain.port.RequestIndex;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Procesador optimizado de una sola pasada.
 *
 * La pertenencia, la primera aparición y el primer resultado se delegan en un
 * {@link RequestIndex}. Cada ejecución obtiene un índice limpio para evitar
 * que claves de corridas anteriores contaminen el lote actual.
 */
public final class LoanRequestBatchOptimizer {

    private static final String NULL_VALIDATION_RESULT =
            "El validador no devolvió un resultado para la solicitud.";
    private static final String MISSING_REQUEST_ID =
            "La solicitud fue reportada como válida pero no tiene un requestId utilizable.";
    private static final String INCONSISTENT_FIRST_RESULT =
            "El índice devolvió un primer resultado que no corresponde a la clave consultada.";

    private final LoanRequestValidator validator;
    private final Supplier<RequestIndex> requestIndexFactory;

    /**
     * Crea un procesador que obtiene un índice nuevo para cada lote.
     */
    public LoanRequestBatchOptimizer(LoanRequestValidator validator) {
        this(validator, SetMapRequestIndex::new);
    }

    /**
     * Crea un procesador sobre un índice suministrado por el llamador.
     * El índice se restablece antes de cada corrida.
     */
    public LoanRequestBatchOptimizer(
            LoanRequestValidator validator, RequestIndex requestIndex) {
        this(validator, reusableIndex(requestIndex));
    }

    public LoanRequestBatchOptimizer(
            RequestIndex requestIndex, LoanRequestValidator validator) {
        this(validator, requestIndex);
    }

    /**
     * Crea un procesador con una fábrica de índices. Es la opción preferida
     * cuando el mismo procesador se reutiliza para muchos lotes.
     */
    public LoanRequestBatchOptimizer(
            LoanRequestValidator validator, Supplier<RequestIndex> requestIndexFactory) {
        this.validator = Objects.requireNonNull(
                validator, "El validador de solicitudes no puede ser nulo.");
        this.requestIndexFactory = Objects.requireNonNull(
                requestIndexFactory, "La fábrica de índices no puede ser nula.");
    }

    /**
     * Procesa el lote en una pasada, manteniendo el orden y produciendo un
     * resultado por elemento. No modifica la colección de entrada.
     */
    public List<LoanRequestResult> processRequests(List<LoanRequest> requests) {
        Objects.requireNonNull(requests, "El lote de solicitudes no puede ser nulo.");

        RequestIndex requestIndex = Objects.requireNonNull(
                requestIndexFactory.get(), "La fábrica devolvió un índice nulo.");
        requestIndex.clear();

        return requests.stream()
                .map(request -> processOne(request, requestIndex))
                .toList();
    }

    /**
     * Ejecuta el algoritmo con un validador puntual y un índice nuevo.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, LoanRequestValidator requestValidator) {
        return new LoanRequestBatchOptimizer(requestValidator).processRequests(requests);
    }

    /**
     * Ejecuta el algoritmo con un índice puntual, útil en pruebas de paridad.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, RequestIndex requestIndex) {
        return new LoanRequestBatchOptimizer(validator, requestIndex).processRequests(requests);
    }

    /**
     * Alias breve para consumidores que nombran la operación como proceso.
     */
    public List<LoanRequestResult> process(List<LoanRequest> requests) {
        return processRequests(requests);
    }

    private LoanRequestResult processOne(LoanRequest request, RequestIndex requestIndex) {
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
        if (!requestIndex.addIfAbsent(validRequestId)) {
            verifyFirstResult(validRequestId, requestIndex);
            return LoanRequestResult.duplicate(validRequestId);
        }

        LoanRequestResult accepted = LoanRequestResult.accepted(validRequestId);
        requestIndex.putFirstResult(validRequestId, accepted);
        return accepted;
    }

    /**
     * La recuperación del primer resultado permite detectar índices que
     * reportan una repetición sin conservar la evidencia de la primera
     * aparición. El resultado de salida sigue siendo el duplicado contractual.
     */
    private void verifyFirstResult(String requestId, RequestIndex requestIndex) {
        Optional<LoanRequestResult> firstResult = requestIndex.getFirstResult(requestId);
        if (firstResult.isEmpty()) {
            return;
        }

        LoanRequestResult stored = firstResult.get();
        if (!requestId.equals(stored.requestId())) {
            throw new IllegalStateException(INCONSISTENT_FIRST_RESULT);
        }
    }

    private static Supplier<RequestIndex> reusableIndex(RequestIndex requestIndex) {
        RequestIndex requiredIndex = Objects.requireNonNull(
                requestIndex, "El índice de solicitudes no puede ser nulo.");
        return () -> requiredIndex;
    }
}