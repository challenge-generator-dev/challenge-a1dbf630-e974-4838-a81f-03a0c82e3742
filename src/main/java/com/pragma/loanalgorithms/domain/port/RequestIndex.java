package com.pragma.loanalgorithms.domain.port;

import com.pragma.loanalgorithms.domain.model.LoanRequestResult;

import java.util.Optional;

/**
 * Puerto de indexación para el procesamiento de un lote de solicitudes.
 *
 * Una instancia representa el estado de una única corrida: el conjunto de
 * identificadores ya vistos y el primer resultado aceptado para cada clave.
 * Las implementaciones deben garantizar que la primera escritura gana y que
 * las consultas no modifican el índice.
 */
public interface RequestIndex {

    /**
     * Registra la clave si todavía no estaba presente.
     *
     * @return {@code true} únicamente para la primera aparición de la clave
     */
    boolean addIfAbsent(String requestId);

    /**
     * Indica si la clave ya fue registrada en este lote.
     */
    boolean contains(String requestId);

    /**
     * Conserva el primer resultado asociado a la clave. Si la clave ya tenía
     * un resultado, la implementación no debe reemplazarlo.
     */
    void putFirstResult(String requestId, LoanRequestResult result);

    /**
     * Recupera el primer resultado almacenado para la clave, si existe.
     */
    Optional<LoanRequestResult> getFirstResult(String requestId);

    /**
     * Cantidad de claves distintas registradas en el índice.
     */
    int size();

    /**
     * Alias semántico para flujos que expresan el registro como una operación
     * de primera aparición.
     */
    default boolean registerIfAbsent(String requestId) {
        return addIfAbsent(requestId);
    }

    /**
     * Alias semántico para almacenar el primer resultado.
     */
    default void saveFirstResult(String requestId, LoanRequestResult result) {
        putFirstResult(requestId, result);
    }

    /**
     * Alias semántico para recuperar el primer resultado.
     */
    default Optional<LoanRequestResult> findFirstResult(String requestId) {
        return getFirstResult(requestId);
    }

    /**
     * Restablece el índice cuando la implementación admite reutilización.
     * Las implementaciones de un solo uso pueden mantener esta operación
     * vacía; el contrato recomendado es entregar una instancia nueva por lote.
     */
    default void clear() {
        // Sin estado que liberar en implementaciones de un solo uso.
    }

    /**
     * Atajo de consulta para validaciones y pruebas.
     */
    default boolean isEmpty() {
        return size() == 0;
    }
}