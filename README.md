# Optimización de algoritmos en Java

El sistema de préstamos de un banco requiere la implementación de algoritmos eficientes para la gestión de solicitudes de préstamos. El objetivo es mejorar la eficiencia del procesamiento de solicitudes utilizando estructuras de datos más eficientes como Set y Map en Java. El sistema debe ser capaz de manejar un alto volumen de solicitudes sin degradar el rendimiento.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Algoritmos eficientes |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación inicial de algoritmos

**Objetivo:** Implementar algoritmos básicos para el procesamiento de solicitudes de préstamos.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea una clase `LoanRequestProcessor` que implemente un método `processRequests` para procesar una lista de solicitudes de préstamos.
- Utiliza estructuras de datos básicas como ArrayList para almacenar las solicitudes.

**Entregable:** Clase `LoanRequestProcessor` con el método `processRequests` implementado.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa la documentación de Java para entender las estructuras de datos básicas.

</details>

### Fase 2: Optimización con Set y Map

**Objetivo:** Optimizar los algoritmos utilizando estructuras de datos más eficientes como Set y Map.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Reanclar la optimización a p3 y p4: processRequests debe conservar su firma y su contrato observable, pero delegar el camino optimizado en un índice respaldado por Set y Map.
- Demostrar la equivalencia con la línea base usando el mismo corpus de solicitudes válidas, inválidas y duplicadas.
- Verificar mediante dobles instrumentados que no existen recorridos anidados para buscar duplicados y que se realiza una operación de registro por solicitud válida.
- Aceptar la fase únicamente si las pruebas de p3 y p4 demuestran la semántica, el costo esperado lineal y el manejo de entradas inválidas.

**Entregable:** Clase LoanRequestProcessor optimizada, con el procesamiento de una pasada encapsulado en LoanRequestBatchOptimizer y SetMapRequestIndex.

<details>
<summary>Pistas de conocimiento</summary>

- Investiga las ventajas de usar Set y Map en Java para mejorar la eficiencia de los algoritmos.

</details>

### Fase 3: Análisis de rendimiento

**Objetivo:** Realizar un análisis de rendimiento de los algoritmos optimizados.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Ejecutar el mismo escenario, volumen de datos y mezcla de solicitudes con JMeter contra las revisiones f1 y f2, conservando los JTL como evidencia.
- Reanclar el análisis a p5 y p6: p5 adapta los resultados JTL al modelo interno y p6 calcula las métricas sin realizar entrada/salida.
- Generar el informe exclusivamente desde PerformanceReport; no completar métricas manualmente ni sustituir mediciones ausentes por valores estimados.
- Incluir configuración del escenario, tamaños de lote, cantidad de muestras, errores y limitaciones del entorno.
- Validar la fase con las pruebas de p5 y p6, incluyendo JTL malformados, muestras fallidas, ventanas inválidas y escenarios no comparables.

**Entregable:** Informe de análisis de rendimiento generado a partir de archivos JTL producidos por JMeter, con throughput, latencia p95, tasa de error y comparación entre la revisión inicial y la optimizada.

<details>
<summary>Pistas de conocimiento</summary>

- Consulta la documentación de Jmeter para aprender cómo realizar pruebas de estrés.

</details>

### Fase 4: Cálculo de complejidad Big O

**Objetivo:** Calcular la complejidad Big O de los algoritmos optimizados.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Instrumentar las revisiones f1 y f2 para obtener conteos de operaciones elementales y entradas auxiliares con al menos tres tamaños de entrada estrictamente crecientes.
- Reanclar el cálculo a p7: ComplexityAnalyzer debe clasificar el crecimiento de los conteos y rechazar muestras insuficientes o ambiguas en lugar de adivinar.
- Generar el documento desde ComplexityReport, definiendo n y mostrando los conteos, razones de crecimiento y clase seleccionada.
- Contrastar la línea base cuadrática con la versión optimizada lineal esperada y explicitar el espacio auxiliar de cada una.
- Documentar los límites del análisis: los tiempos de JMeter no demuestran Big O, las operaciones hash O(1) son esperadas y una degradación masiva de hashing puede empeorar el caso optimizado.
- Aceptar la fase únicamente si las pruebas de p7 validan crecimiento lineal, cuadrático, linealítmico y los casos de muestras inválidas o indeterminadas.

**Entregable:** Documento de complejidad Big O que contrasta la línea base y la versión optimizada, sustentado en conteos de operaciones y en los informes producidos por ComplexityAnalyzer.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa los conceptos de complejidad algorítmica y Big O para realizar el análisis.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las estructuras de datos Set y Map y cómo se utilizan en Java?
- **paraQueSirve**: ¿Para qué sirven las estructuras de datos Set y Map en la optimización de algoritmos?
- **comoSeUsa**: ¿Cómo se implementan y utilizan Set y Map en la clase `LoanRequestProcessor`?
- **erroresComunes**: ¿Qué errores comunes se pueden cometer al utilizar Set y Map en la optimización de algoritmos?
- **queDecisionesImplica**: ¿Qué decisiones implica la elección de estructuras de datos en la optimización de algoritmos?

## Criterios de Evaluacion

- Implementación de algoritmos básicos utilizando ArrayList.
- Optimización de algoritmos utilizando Set y Map.
- Realización de pruebas de estrés con Jmeter y análisis de resultados.
- Cálculo de la complejidad Big O de los algoritmos optimizados.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación inicial de algoritmos | Orquestación de lotes y detección lineal de duplicados | — | processRequests produce un resultado por cada elemento, conserva el orden de entrada y no modifica la lista recibida.; Una solicitud es válida únicamente cuando requestId y applicantId no son blank, amount es mayor que cero y termMonths es mayor que cero.; La línea base detecta duplicados comparando cada requestId válido con los identificadores válidos ya vistos, sin utilizar Set ni Map.; Los elementos nulos o inválidos generan resultados de error sin interrumpir el lote; una lista nula se rechaza con IllegalArgumentException.; Las pruebas unitarias de p1 y p2 cubren lotes válidos, inválidos, duplicados, vacíos y nulos. | — | — |
| f1 — Implementación inicial de algoritmos | Validación de invariantes y acumulación de errores | `src/main/java/com/pragma/loanalgorithms/application/service/LoanRequestProcessingService.java:DefaultLoanRequestValidator` | processRequests produce un resultado por cada elemento, conserva el orden de entrada y no modifica la lista recibida.; Una solicitud es válida únicamente cuando requestId y applicantId no son blank, amount es mayor que cero y termMonths es mayor que cero.; La línea base detecta duplicados comparando cada requestId válido con los identificadores válidos ya vistos, sin utilizar Set ni Map.; Los elementos nulos o inválidos generan resultados de error sin interrumpir el lote; una lista nula se rechaza con IllegalArgumentException.; Las pruebas unitarias de p1 y p2 cubren lotes válidos, inválidos, duplicados, vacíos y nulos. | — | — |
| f2 — Optimización con Set y Map | Diseño de algoritmos de una pasada con puertos | — | El procesamiento optimizado produce exactamente los mismos resultados y en el mismo orden que la línea base para un corpus equivalente.; SetMapRequestIndex utiliza un Set para determinar la primera aparición y un Map para conservar el primer resultado sin sobrescribirlo.; El procesamiento realiza una sola pasada y una operación de registro por solicitud válida, sin búsquedas lineales de duplicados.; El costo esperado del lote es O(n) en tiempo y O(n) en espacio auxiliar, bajo el supuesto de operaciones hash esperadas O(1).; Las pruebas cubren lotes grandes, duplicados, elementos inválidos, lotes vacíos o nulos y fallos del índice. | — | — |
| f2 — Optimización con Set y Map | Uso eficiente de HashSet y HashMap | — | El procesamiento optimizado produce exactamente los mismos resultados y en el mismo orden que la línea base para un corpus equivalente.; SetMapRequestIndex utiliza un Set para determinar la primera aparición y un Map para conservar el primer resultado sin sobrescribirlo.; El procesamiento realiza una sola pasada y una operación de registro por solicitud válida, sin búsquedas lineales de duplicados.; El costo esperado del lote es O(n) en tiempo y O(n) en espacio auxiliar, bajo el supuesto de operaciones hash esperadas O(1).; Las pruebas cubren lotes grandes, duplicados, elementos inválidos, lotes vacíos o nulos y fallos del índice. | — | — |
| f3 — Análisis de rendimiento | Adaptación robusta de resultados externos | `src/main/java/com/pragma/loanalgorithms/infrastructure/adapter/out/jmeter/JmeterResultParser.java:JmeterResultParser` | El informe identifica las revisiones inicial y optimizada y demuestra que ambas se ejecutaron con el mismo escenario JMeter.; Para cada revisión se reportan cantidad de solicitudes, throughput, latencia p95 y tasa de error calculados desde los JTL.; La comparación expresa la variación de throughput y p95 sin ocultar errores ni diferencias en la cantidad de muestras.; Los archivos JTL utilizados son trazables desde el informe y las métricas pueden reproducirse con p5 y p6.; Entradas vacías, filas malformadas, tiempos negativos, ventanas de observación nulas o escenarios distintos producen errores explícitos. | — | — |
| f3 — Análisis de rendimiento | Cálculo verificable de métricas de rendimiento | — | El informe identifica las revisiones inicial y optimizada y demuestra que ambas se ejecutaron con el mismo escenario JMeter.; Para cada revisión se reportan cantidad de solicitudes, throughput, latencia p95 y tasa de error calculados desde los JTL.; La comparación expresa la variación de throughput y p95 sin ocultar errores ni diferencias en la cantidad de muestras.; Los archivos JTL utilizados son trazables desde el informe y las métricas pueden reproducirse con p5 y p6.; Entradas vacías, filas malformadas, tiempos negativos, ventanas de observación nulas o escenarios distintos producen errores explícitos. | — | — |
| f4 — Cálculo de complejidad Big O | Clasificación de crecimiento y reconocimiento de límites | — | El documento define n y reporta tiempo y espacio auxiliar tanto para la línea base como para la versión optimizada.; La conclusión esperada es O(n²) de tiempo para la línea base y O(n) esperado para la versión con Set y Map, con O(n) de espacio auxiliar en ambas.; Cada conclusión incluye una tabla de tamaños, operaciones y entradas auxiliares que permite reproducir la clasificación.; El documento distingue costo esperado y peor caso de las tablas hash y no presenta las mediciones de JMeter como prueba de complejidad.; ComplexityAnalyzer no emite una clasificación cuando los datos son insuficientes, inconsistentes o no corresponden a una clase soportada. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| CRISTIAN, debe mejorar su algoritmia en java, aprendiendo a usar estructuras de datos mas eficientes como set y map. | sin ubicar | Verificada |

## Herramientas

- **Jmeter**: Herramienta de trabajo del candidato: usala en la fase donde se depura o se prueba la solucion (no es una dependencia del proyecto).
- **pruebas de estrés**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Análisis de algoritmos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
