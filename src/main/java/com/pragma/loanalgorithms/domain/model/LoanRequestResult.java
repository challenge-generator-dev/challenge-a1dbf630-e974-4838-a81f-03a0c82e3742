package com.pragma.loanalgorithms.domain.model;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Resultado inmutable de procesar un elemento del lote.
 * Garantiza el contrato de un resultado por elemento: siempre hay un
 * requestId (posiblemente nulo si la entrada lo era), un estado no nulo y
 * una lista de errores defensivamente copiada que nunca expone la colección
 * mutable del llamador ni contiene referencias nulas.
 *
 * @param requestId identificador de la solicitud que originó el resultado
 * @param status    estado final del elemento procesado
 * @param errors    violaciones o motivos de rechazo, vacío cuando fue aceptado
 */
public record LoanRequestResult(String requestId, LoanRequestStatus status, List<String> errors) {

    private static final String NULL_STATUS_ERROR =
            "El estado del resultado era nulo y se normalizó a INVALID.";

    public LoanRequestResult {
        List<String> sanitized = sanitize(errors);
        if (status == null) {
            status = LoanRequestStatus.INVALID;
            sanitized = Stream.concat(sanitized.stream(), Stream.of(NULL_STATUS_ERROR)).toList();
        }
        errors = List.copyOf(sanitized);
    }

    /**
     * Construye un resultado aceptado sin errores.
     */
    public static LoanRequestResult accepted(String requestId) {
        return new LoanRequestResult(requestId, LoanRequestStatus.ACCEPTED, List.of());
    }

    /**
     * Construye un resultado inválido a partir de una colección de violaciones.
     */
    public static LoanRequestResult invalid(String requestId, List<String> errors) {
        return new LoanRequestResult(requestId, LoanRequestStatus.INVALID, errors);
    }

    /**
     * Construye un resultado inválido con un único motivo de rechazo.
     */
    public static LoanRequestResult invalid(String requestId, String error) {
        List<String> errors = error == null || error.isBlank() ? List.of() : List.of(error);
        return new LoanRequestResult(requestId, LoanRequestStatus.INVALID, errors);
    }

    /**
     * Construye el resultado de una clave repetida. El motivo deja explícito
     * que solo la primera aparición se considera aceptada.
     */
    public static LoanRequestResult duplicate(String requestId) {
        String message = "La solicitud con requestId '" + requestId
                + "' ya fue procesada en este lote; se conserva solo la primera aparición.";
        return new LoanRequestResult(requestId, LoanRequestStatus.DUPLICATE, List.of(message));
    }

    /**
     * Indica si el resultado contiene al menos un motivo de rechazo.
     */
    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    /**
     * Cantidad de violaciones asociadas al resultado.
     */
    public int errorCount() {
        return errors.size();
    }

    /**
     * Primer motivo de rechazo, si existe, para logs y respuestas resumidas.
     */
    public Optional<String> firstError() {
        return errors.stream().findFirst();
    }

    public boolean isAccepted() {
        return status == LoanRequestStatus.ACCEPTED;
    }

    public boolean isInvalid() {
        return status == LoanRequestStatus.INVALID;
    }

    public boolean isDuplicate() {
        return status == LoanRequestStatus.DUPLICATE;
    }

    private static List<String> sanitize(List<String> source) {
        if (source == null || source.isEmpty()) {
            return List.of();
        }
        return source.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(message -> !message.isEmpty())
                .toList();
    }
}