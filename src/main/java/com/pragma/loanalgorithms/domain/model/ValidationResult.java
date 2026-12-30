package com.pragma.loanalgorithms.domain.model;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Resultado inmutable de validar una solicitud.
 * La validación es acumulativa: una solicitud puede reportar varias
 * violaciones a la vez y el procesador nunca debe detenerse en la primera.
 * El invariante del record es que, si existe al menos una violación, el
 * resultado no puede marcarse como válido aunque el llamador lo intente.
 *
 * @param valid      true únicamente cuando no hay violaciones
 * @param violations mensajes de violación normalizados y sin nulos
 */
public record ValidationResult(boolean valid, List<String> violations) {

    public ValidationResult {
        violations = sanitize(violations);
        if (!violations.isEmpty()) {
            valid = false;
        }
    }

    /**
     * Resultado válido reutilizable: no contiene violaciones.
     */
    public static ValidationResult ok() {
        return new ValidationResult(true, List.of());
    }

    /**
     * Resultado inválido con todas las violaciones encontradas.
     */
    public static ValidationResult invalid(List<String> violations) {
        return new ValidationResult(false, violations);
    }

    /**
     * Resultado inválido con una única violación.
     */
    public static ValidationResult invalid(String violation) {
        if (violation == null || violation.isBlank()) {
            return new ValidationResult(false, List.of());
        }
        return new ValidationResult(false, List.of(violation));
    }

    /**
     * Combina dos resultados acumulando violaciones de ambos. Es la operación
     * que permite componer reglas de validación sin perder diagnósticos.
     */
    public ValidationResult merge(ValidationResult other) {
        if (other == null) {
            return this;
        }
        List<String> combined = Stream.concat(violations.stream(), other.violations.stream()).toList();
        return new ValidationResult(valid && other.valid, combined);
    }

    /**
     * Indica si existe al menos una violación registrada.
     */
    public boolean hasViolations() {
        return !violations.isEmpty();
    }

    /**
     * Cantidad de violaciones acumuladas.
     */
    public int violationCount() {
        return violations.size();
    }

    /**
     * Primera violación para mensajes resumidos, si existe.
     */
    public Optional<String> firstViolation() {
        return violations.stream().findFirst();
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