package com.pragma.loanalgorithms.application.port.out;

/**
 * Puerto de salida que entrega el contenido de un resultado de JMeter sin
 * exponer su origen físico: archivo local, classpath, memoria o almacenamiento
 * remoto. La aplicación depende únicamente de esta abstracción y el adaptador
 * concreto decide cómo obtener el texto.
 *
 * <p>El contrato es de solo lectura. La implementación puede abrir y cerrar
 * internamente los recursos necesarios, pero nunca debe filtrar al núcleo
 * excepciones de infraestructura ni rutas físicas.</p>
 *
 * <p>La cadena devuelta representa el JTL completo, normalmente en formato CSV.
 * No se transforma ni se recorta en este nivel: la interpretación de encabezados,
 * comillas y conversiones pertenece al parser.</p>
 */
@FunctionalInterface
public interface JmeterResultSource {

    /**
     * Lee el contenido textual completo de la fuente JTL.
     *
     * @return contenido del resultado en UTF-8; nunca {@code null}. Una fuente
     *         sin datos devuelve una cadena vacía para que el parser informe el
     *         problema de estructura con su propio diagnóstico controlado.
     */
    String readContent();
}