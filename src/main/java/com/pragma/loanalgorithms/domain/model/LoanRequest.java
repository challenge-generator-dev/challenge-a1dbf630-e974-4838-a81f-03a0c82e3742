package com.pragma.loanalgorithms.domain.model;

import java.math.BigDecimal;

/**
 * Solicitud de préstamo inmutable que viaja por todo el núcleo de algoritmos.
 * El record no lanza excepciones por datos ausentes: la ausencia se representa
 * con nulos o valores no válidos para que la capa de validación acumule todas
 * las violaciones en un único resultado controlado, sin NullPointerException.
 *
 * @param requestId   identificador de la solicitud, usado como clave de duplicados
 * @param applicantId identificador del solicitante
 * @param amount      monto solicitado, puede ser nulo para ser reportado como violación
 * @param termMonths  plazo en meses, puede ser cero o negativo para ser reportado
 */
public record LoanRequest(String requestId, String applicantId, BigDecimal amount, int termMonths) {

    /**
     * Constructor de conveniencia para montos expresados como double.
     * Se delega en {@link BigDecimal#valueOf(double)} para evitar la
     * representación binaria inexacta de literales como 0.1.
     */
    public LoanRequest(String requestId, String applicantId, double amount, int termMonths) {
        this(requestId, applicantId, BigDecimal.valueOf(amount), termMonths);
    }

    /**
     * Constructor de conveniencia para montos enteros expresados en la unidad
     * monetaria base, útil en pruebas y en lotes de datos sintéticos.
     */
    public LoanRequest(String requestId, String applicantId, long amount, int termMonths) {
        this(requestId, applicantId, BigDecimal.valueOf(amount), termMonths);
    }

    /**
     * Indica si la clave de la solicitud es utilizable para detección de
     * duplicados. Las claves nulas o blank no participan en el índice.
     */
    public boolean hasRequestId() {
        return requestId != null && !requestId.isBlank();
    }

    /**
     * Indica si el solicitante tiene un identificador con contenido útil.
     */
    public boolean hasApplicantId() {
        return applicantId != null && !applicantId.isBlank();
    }

    /**
     * Evalúa el monto de forma segura frente a nulos: solo es válido un
     * monto estrictamente positivo.
     */
    public boolean hasPositiveAmount() {
        return amount != null && amount.signum() > 0;
    }

    /**
     * Evalúa el plazo: debe ser un número entero positivo de meses.
     */
    public boolean hasValidTerm() {
        return termMonths > 0;
    }

    /**
     * Atajo semántico para los algoritmos de indexación: solo las solicitudes
     * con clave válida participan en la detección de duplicados.
     */
    public boolean isEligibleForDuplicateDetection() {
        return hasRequestId();
    }

    /**
     * Devuelve el identificador recortado para mensajes y diagnósticos, sin
     * alterar la clave original usada por los algoritmos de duplicados.
     */
    public String displayRequestId() {
        return hasRequestId() ? requestId.trim() : "<sin-requestId>";
    }
}