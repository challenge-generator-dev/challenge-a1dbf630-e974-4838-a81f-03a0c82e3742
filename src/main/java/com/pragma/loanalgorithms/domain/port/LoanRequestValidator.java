package com.pragma.loanalgorithms.domain.port;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.ValidationResult;

/**
 * Puerto de dominio para validar solicitudes sin acoplar el procesador de
 * algoritmos a una implementación concreta.
 *
 * Contrato obligatorio para toda implementación:
 * <ul>
 *   <li>Una solicitud nula produce un {@link ValidationResult} inválido
 *       controlado, nunca un NullPointerException.</li>
 *   <li>Se acumulan todas las violaciones detectables en una sola pasada.</li>
 *   <li>No se modifica la solicitud recibida ni se retiene estado mutable
 *       entre invocaciones.</li>
 * </ul>
 */
@FunctionalInterface
public interface LoanRequestValidator {

    /**
     * Valida una solicitud y devuelve el acumulado de violaciones.
     *
     * @param request solicitud a validar, potencialmente nula
     * @return resultado inválido controlado si la solicitud es nula o viola
     *         reglas; resultado válido únicamente cuando no hay violaciones
     */
    ValidationResult validate(LoanRequest request);

    /**
     * Atajo de consulta para flujos que solo necesitan la decisión booleana.
     * Delega siempre en {@link #validate(LoanRequest)} para no duplicar reglas.
     */
    default boolean isValid(LoanRequest request) {
        ValidationResult result = validate(request);
        return result != null && result.valid();
    }
}