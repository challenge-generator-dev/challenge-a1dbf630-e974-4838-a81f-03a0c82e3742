package com.pragma.loanalgorithms.domain.model;

/**
 * Estados posibles de una solicitud dentro de un lote procesado.
 * El orden de declaración es estable porque los algoritmos deben producir
 * exactamente un resultado por elemento y conservar el orden de entrada,
 * independientemente de si la implementación usa listas, conjuntos o mapas.
 */
public enum LoanRequestStatus {

    ACCEPTED("ACCEPTED", "Solicitud válida y única dentro del lote."),
    INVALID("INVALID", "Solicitud rechazada por una o más violaciones de validación."),
    DUPLICATE("DUPLICATE", "Solicitud válida cuya clave ya apareció antes en el mismo lote.");

    private final String code;
    private final String description;

    LoanRequestStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Código estable para serialización y para los reportes de estrés.
     */
    public String code() {
        return code;
    }

    /**
     * Descripción legible usada en documentación y mensajes de diagnóstico.
     */
    public String description() {
        return description;
    }

    /**
     * Indica si el estado representa el único camino exitoso del flujo.
     */
    public boolean isAccepted() {
        return this == ACCEPTED;
    }

    /**
     * Indica si el estado representa un rechazo, sea por datos inválidos o
     * por repetición de la clave dentro del lote.
     */
    public boolean isRejected() {
        return this == INVALID || this == DUPLICATE;
    }

    /**
     * Resuelve un estado a partir de su código, ignorando mayúsculas.
     * Se usa al reconstruir resultados desde adaptadores externos.
     *
     * @throws IllegalArgumentException si el código es nulo o desconocido
     */
    public static LoanRequestStatus fromCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("El código de estado no puede ser nulo ni blank.");
        }
        for (LoanRequestStatus status : values()) {
            if (status.code.equalsIgnoreCase(code.trim())) {
                return status;
            }
        }
        throw new IllegalArgumentException("Código de estado desconocido: " + code);
    }
}