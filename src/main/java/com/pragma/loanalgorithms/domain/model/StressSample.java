package com.pragma.loanalgorithms.domain.model;

/**
 * Muestra individual de un resultado JTL de JMeter.
 * Modela tanto muestras exitosas como fallidas: las fallidas no se descartan
 * porque alimentan la tasa de error y las métricas de latencia. El dominio
 * no conoce el formato CSV ni la herramienta externa; solo recibe valores
 * ya parseados por el adaptador de infraestructura.
 *
 * @param timeStamp instante de inicio de la muestra en milisegundos epoch
 * @param elapsed   duración de la muestra en milisegundos, nunca negativa
 * @param label     etiqueta del sampler, normalizada a cadena vacía si es nula
 * @param success   true si JMeter marcó la muestra como exitosa
 */
public record StressSample(long timeStamp, long elapsed, String label, boolean success) {

    public StressSample {
        if (elapsed < 0) {
            throw new IllegalArgumentException(
                    "La duración de una muestra JTL no puede ser negativa: " + elapsed);
        }
        label = label == null ? "" : label.trim();
    }

    /**
     * Alias semántico de la duración para cálculos de latencia.
     */
    public long durationMillis() {
        return elapsed;
    }

    /**
     * Duración expresada en segundos para reportes de throughput y latencia.
     */
    public double elapsedSeconds() {
        return elapsed / 1000.0;
    }

    /**
     * Instante de fin aproximado de la muestra, usado para construir la
     * ventana de observación del throughput.
     */
    public long endTimestamp() {
        return timeStamp + elapsed;
    }

    /**
     * Indica si la muestra representa un fallo de JMeter.
     */
    public boolean isFailed() {
        return !success;
    }

    /**
     * Indica si la muestra representa una ejecución exitosa.
     */
    public boolean isSuccessful() {
        return success;
    }

    /**
     * Indica si la etiqueta tiene contenido útil para agrupaciones.
     */
    public boolean hasLabel() {
        return !label.isBlank();
    }

    /**
     * Determina si la muestra cae dentro de una ventana de observación
     * inclusiva, expresada en milisegundos epoch.
     */
    public boolean isWithinWindow(long windowStartInclusive, long windowEndInclusive) {
        return timeStamp >= windowStartInclusive && timeStamp <= windowEndInclusive;
    }
}