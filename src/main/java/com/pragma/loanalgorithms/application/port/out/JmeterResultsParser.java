package com.pragma.loanalgorithms.application.port.out;

import com.pragma.loanalgorithms.domain.model.StressSample;

import java.util.List;

/**
 * Puerto de salida para convertir una fuente JTL en muestras de estrés sin
 * acoplar la aplicación al parser concreto ni a la instalación de JMeter.
 *
 * <p>El contrato es todo o nada: la implementación devuelve la lista completa
 * cuando el documento es válido o informa una falla con el número de línea.
 * Nunca se entrega una lista parcial que oculte registros descartados.</p>
 *
 * <p>Las columnas se resuelven por el nombre del encabezado, no por posición.
 * Las muestras fallidas forman parte del resultado porque alimentan la tasa de
 * error y las métricas de latencia.</p>
 */
@FunctionalInterface
public interface JmeterResultsParser {

    /**
     * Interpreta la fuente recibida y construye las muestras del dominio.
     *
     * @param source fuente JTL no nula, abierta de forma lógica por el puerto
     * @return lista inmutable de muestras en el orden del archivo; puede estar
     *         vacía únicamente cuando el JTL contiene solo el encabezado
     * @throws IllegalArgumentException si la fuente es nula, el contenido no
     *         tiene una estructura JTL válida o un valor no puede convertirse
     */
    List<StressSample> parse(JmeterResultSource source);
}