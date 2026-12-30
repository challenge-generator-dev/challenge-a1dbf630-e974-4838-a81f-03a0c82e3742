# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/pragma/loanalgorithms/application/service/LoanRequestProcessingService.java` — La fase f1 se implementa aqui: este archivo es el ejercicio.
- `src/main/java/com/pragma/loanalgorithms/infrastructure/adapter/in/web/LoanProcessingController.java` — La fase f2 se implementa aqui: este archivo es el ejercicio.
- `src/main/java/com/pragma/loanalgorithms/infrastructure/adapter/out/jmeter/JmeterResultParser.java` — La pieza p5 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Herramientas

- **Jmeter**: Herramienta de trabajo del candidato: usala en la fase donde se depura o se prueba la solucion (no es una dependencia del proyecto).
- **pruebas de estrés**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Análisis de algoritmos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
CONSTRUYE algoritmos eficientes, reconociendo los límites y costo computacional del código que construye.

### Reto
- Tema: Algoritmos eficientes
- Seniority: advanced-l2
- Tipo: practical
- Título: Optimización de algoritmos en Java
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación inicial de algoritmos — objetivo: Implementar algoritmos básicos para el procesamiento de solicitudes de préstamos. — entregable (NO resolver): Clase `LoanRequestProcessor` con el método `processRequests` implementado.
- Fase 2: Optimización con Set y Map — objetivo: Optimizar los algoritmos utilizando estructuras de datos más eficientes como Set y Map. — entregable (NO resolver): Clase LoanRequestProcessor optimizada, con el procesamiento de una pasada encapsulado en LoanRequestBatchOptimizer y SetMapRequestIndex.
- Fase 3: Análisis de rendimiento — objetivo: Realizar un análisis de rendimiento de los algoritmos optimizados. — entregable (NO resolver): Informe de análisis de rendimiento generado a partir de archivos JTL producidos por JMeter, con throughput, latencia p95, tasa de error y comparación entre la revisión inicial y la optimizada.
- Fase 4: Cálculo de complejidad Big O — objetivo: Calcular la complejidad Big O de los algoritmos optimizados. — entregable (NO resolver): Documento de complejidad Big O que contrasta la línea base y la versión optimizada, sustentado en conteos de operaciones y en los informes producidos por ComplexityAnalyzer.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/model/LoanRequest.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/model/LoanRequestStatus.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/model/LoanRequestResult.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/model/ValidationResult.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/model/StressSample.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/port/LoanRequestValidator.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/application/service/LoanRequestProcessingService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loanalgorithms.application.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.model.ValidationResult;
import com.pragma.loanalgorithms.domain.port.LoanRequestValidator;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

/**
 * Caso de uso de procesamiento de lotes de solicitudes de préstamo.
 * Expone la línea base y la versión optimizada con paridad semántica:
 * un resultado por elemento, orden de entrada preservado y solo las
 * solicitudes válidas participan en la detección de duplicados.
 *
 * Se registra como bean de Spring para que el controlador de entrada lo
 * reciba por inyección de constructor. El constructor sin argumentos es el
 * que usa el contenedor; el constructor con validador queda para pruebas.
 */
@Service
public final class LoanRequestProcessingService {

    private static final String NULL_VALIDATOR_RESULT =
            "El validador no devolvió un resultado para la solicitud.";

    private final LoanRequestValidator validator;

    /**
     * Constructor por defecto: usa el validador de dominio sin estado.
     */
    public LoanRequestProcessingService() {
        this(new DefaultLoanRequestValidator());
    }

    /**
     * Permite sustituir la estrategia de validación sin acoplar el caso de uso
     * a una implementación concreta del puerto.
     *
     * @param validator validador no nulo y reutilizable entre lotes
     */
    public LoanRequestProcessingService(LoanRequestValidator validator) {
        this.validator = Objects.requireNonNull(
                validator, "El validador de solicitudes es obligatorio.");
    }

    /**
     * Procesa un lote con el algoritmo inicial: pertenencia por recorrido
     * lineal sobre una lista de identificadores ya aceptados.
     *
     * @param requests lote de solicitudes, puede contener elementos nulos
     * @return resultados inmutables en el mismo orden de entrada
     */
    public List<LoanRequestResult> processBaseline(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): processBaseline");
    }

    /**
     * Procesa un lote con pertenencia esperada O(1): un HashSet detecta las
     * claves ya vistas y un HashMap conserva el primer resultado aceptado.
     * Ambas estructuras se crean dentro de la llamada para evitar fugas de
     * estado entre solicitudes, corridas o lotes concurrentes.
     *
     * @param requests lote de solicitudes, puede contener elementos nulos
     * @return resultados inmutables en el mismo orden de entrada
     */
    public List<LoanRequestResult> processOptimized(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): processOptimized");
    }

    /**
     * Alias semántico de la línea base para consumidores del caso de uso.
     */
    public List<LoanRequestResult> baseline(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): baseline");
    }

    /**
     * Alias semántico de la versión optimizada para consumidores del caso de uso.
     */
    public List<LoanRequestResult> optimized(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): optimized");
    }

    /**
     * Contrato de la fase inicial: procesa con la línea base. Las fases de
     * optimización pueden comparar este resultado con processOptimized.
     */
    public List<LoanRequestResult> processRequests(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): processRequests");
    }

    /**
     * Expone la validación acumulativa sin ejecutar detección de duplicados.
     */
    public List<ValidationResult> validateBatch(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): validateBatch");
    }

    private ValidationResult validate(LoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): validate");
    }

    private static LoanRequestResult toInvalidResult(
            LoanRequest request, ValidationResult validation) {
              throw new UnsupportedOperationException("TODO(reto): toInvalidResult");
            }
}

/**
 * Validador de dominio sin estado. Acumula todas las violaciones de una
 * solicitud en una sola pasada y representa la ausencia de la solicitud como
 * un resultado inválido controlado, nunca como NullPointerException.
 */
final class DefaultLoanRequestValidator implements LoanRequestValidator {

    static final String REQUEST_REQUIRED = "REQUEST_REQUIRED";
    static final String REQUEST_ID_REQUIRED = "REQUEST_ID_REQUIRED";
    static final String APPLICANT_ID_REQUIRED = "APPLICANT_ID_REQUIRED";
    static final String AMOUNT_MUST_BE_POSITIVE = "AMOUNT_MUST_BE_POSITIVE";
    static final String TERM_MONTHS_MUST_BE_POSITIVE = "TERM_MONTHS_MUST_BE_POSITIVE";

    @Override
    public ValidationResult validate(LoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): validate");
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/infrastructure/adapter/out/jmeter/JmeterResultParser.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loanalgorithms.infrastructure.adapter.out.jmeter;

import com.pragma.loanalgorithms.application.port.out.JmeterResultSource;
import com.pragma.loanalgorithms.application.port.out.JmeterResultsParser;
import com.pragma.loanalgorithms.domain.model.StressSample;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Adaptador de infraestructura que transforma un JTL CSV de JMeter en muestras
 * del dominio. Las columnas se resuelven por el nombre del encabezado, por lo
 * que el orden del archivo no forma parte del contrato.
 *
 * <p>El parser conserva las muestras fallidas porque son necesarias para
 * calcular la tasa de error. Ante un problema estructural o de conversión no
 * devuelve resultados parciales: lanza una excepción que identifica la línea.</p>
 */
public final class JmeterResultParser implements JmeterResultsParser {

    private static final List<String> REQUIRED_HEADERS =
            List.of("timestamp", "elapsed", "label", "success");

    private static final Map<String, String> HEADER_NAMES = Map.of(
            "timestamp", "timeStamp",
            "elapsed", "elapsed",
            "label", "label",
            "success", "success"
    );

    private record CsvRecord(List<String> fields, int line) {
    }

    private record Columns(int timestamp, int elapsed, int label, int success) {
    }

    /**
     * Error controlado de adaptación JTL. También se expone una variante de
     * paquete con el nombre simple para que las pruebas del adaptador puedan
     * verificar el tipo sin conocer su ubicación interna.
     */
    public static class JmeterResultParseException extends IllegalArgumentException {

        public JmeterResultParseException(String message) {
            super(message);
        }

        public JmeterResultParseException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    @Override
    public List<StressSample> parse(JmeterResultSource source) {
      throw new UnsupportedOperationException("TODO(reto): parse");
    }

    private static Columns resolveColumns(CsvRecord header) {
      throw new UnsupportedOperationException("TODO(reto): resolveColumns");
    }

    private static String normalizeHeader(String rawHeader, int columnIndex) {
      throw new UnsupportedOperationException("TODO(reto): normalizeHeader");
    }

    private static StressSample toSample(CsvRecord row, Columns columns) {
      throw new UnsupportedOperationException("TODO(reto): toSample");
    }

    private static long parseLong(String rawValue, String column, int line) {
      throw new UnsupportedOperationException("TODO(reto): parseLong");
    }

    private static boolean parseSuccess(String rawValue, int line) {
      throw new UnsupportedOperationException("TODO(reto): parseSuccess");
    }

    /**
     * Parser CSV de una pasada. Resuelve comillas dobles, comas dentro de
     * campos entrecomillados y saltos de línea CRLF o LF sin depender de
     * posiciones fijas. Los números de línea son físicos y comienzan en uno.
     */
    private static List<CsvRecord> parseCsv(String content) {
      throw new UnsupportedOperationException("TODO(reto): parseCsv");
    }

    private static boolean containsOnlyWhitespace(StringBuilder value) {
      throw new UnsupportedOperationException("TODO(reto): containsOnlyWhitespace");
    }

    private static String readSource(JmeterResultSource source) {
      throw new UnsupportedOperationException("TODO(reto): readSource");
    }

    /**
     * Obtiene el contenido desde el contrato de la fuente sin conocer su
     * implementación. El puerto puede exponer líneas, texto completo, un
     * flujo o un lector; el adaptador solo necesita el contenido JTL.
     */
    private static Object extractPayload(JmeterResultSource source) {
      throw new UnsupportedOperationException("TODO(reto): extractPayload");
    }

    private static Method selectReadMethod(Class<?> sourceType) {
      throw new UnsupportedOperationException("TODO(reto): selectReadMethod");
    }

    private static int sourceMethodScore(Method method) {
      throw new UnsupportedOperationException("TODO(reto): sourceMethodScore");
    }

    private static int payloadTypeScore(Class<?> type) {
      throw new UnsupportedOperationException("TODO(reto): payloadTypeScore");
    }

    private static String payloadToText(Object payload) {
      throw new UnsupportedOperationException("TODO(reto): payloadToText");
    }

    private static String doPayloadToText(Object payload) throws IOException {
      throw new UnsupportedOperationException("TODO(reto): doPayloadToText");
    }

    private static String readAll(Reader reader) throws IOException {
      throw new UnsupportedOperationException("TODO(reto): readAll");
    }

    private static String readAll(InputStream input) throws IOException {
      throw new UnsupportedOperationException("TODO(reto): readAll");
    }

    private static void appendLine(StringBuilder text, Object value) {
      throw new UnsupportedOperationException("TODO(reto): appendLine");
    }

    private static JmeterResultParseException failure(String message) {
      throw new UnsupportedOperationException("TODO(reto): failure");
    }

    private static JmeterResultParseException failure(String message, Throwable cause) {
      throw new UnsupportedOperationException("TODO(reto): failure");
    }
}

final class JmeterResultParseException extends JmeterResultParser.JmeterResultParseException {

    JmeterResultParseException(String message) {
        super(message);
    }

    JmeterResultParseException(String message, Throwable cause) {
        super(message, cause);
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/port/RequestIndex.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/service/LoanRequestProcessor.java ===
package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.model.ValidationResult;
import com.pragma.loanalgorithms.domain.port.LoanRequestValidator;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * Línea base deliberadamente sencilla para el procesamiento de solicitudes.
 *
 * Conserva los identificadores válidos en una lista enlazada y resuelve la
 * pertenencia con una búsqueda lineal. Esto produce una complejidad temporal
 * cuadrática en el peor caso, que sirve como punto de comparación para la
 * implementación optimizada con estructuras de hash.
 */
public final class LoanRequestProcessor {

    private static final String NULL_VALIDATION_RESULT =
            "El validador no devolvió un resultado para la solicitud.";
    private static final String MISSING_REQUEST_ID =
            "La solicitud fue reportada como válida pero no tiene un requestId utilizable.";

    private final LoanRequestValidator validator;

    public LoanRequestProcessor(LoanRequestValidator validator) {
        this.validator = Objects.requireNonNull(
                validator, "El validador de solicitudes no puede ser nulo.");
    }

    /**
     * Procesa el lote completo sin modificar la lista recibida.
     *
     * El resultado contiene exactamente un elemento por posición de entrada,
     * conserva el orden original y nunca incluye referencias nulas.
     */
    public List<LoanRequestResult> processRequests(List<LoanRequest> requests) {
        Objects.requireNonNull(requests, "El lote de solicitudes no puede ser nulo.");

        LinkedList<String> seenRequestIds = new LinkedList<>();
        return requests.stream()
                .map(request -> processOne(request, seenRequestIds))
                .toList();
    }

    /**
     * Sobrecarga de conveniencia para ejecutar la línea base con un validador
     * puntual sin compartir estado entre corridas.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, LoanRequestValidator requestValidator) {
        return new LoanRequestProcessor(requestValidator).processRequests(requests);
    }

    /**
     * Alias breve para consumidores que nombran la operación como proceso.
     */
    public List<LoanRequestResult> process(List<LoanRequest> requests) {
        return processRequests(requests);
    }

    private LoanRequestResult processOne(LoanRequest request, List<String> seenRequestIds) {
        String requestId = request == null ? null : request.requestId();
        ValidationResult validation = validator.validate(request);

        if (validation == null) {
            return LoanRequestResult.invalid(requestId, NULL_VALIDATION_RESULT);
        }
        if (!validation.valid()) {
            return LoanRequestResult.invalid(requestId, validation.violations());
        }
        if (request == null || !request.isEligibleForDuplicateDetection()) {
            return LoanRequestResult.invalid(requestId, MISSING_REQUEST_ID);
        }

        String validRequestId = request.requestId();
        if (containsLinearly(seenRequestIds, validRequestId)) {
            return LoanRequestResult.duplicate(validRequestId);
        }

        seenRequestIds.add(validRequestId);
        return LoanRequestResult.accepted(validRequestId);
    }

    /**
     * Búsqueda lineal explícita: es la operación que hace visible el costo
     * cuadrático de la línea base cuando el lote crece.
     */
    private boolean containsLinearly(List<String> seenRequestIds, String requestId) {
        for (String seenRequestId : seenRequestIds) {
            if (seenRequestId.equals(requestId)) {
                return true;
            }
        }
        return false;
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/service/LoanRequestBatchOptimizer.java ===
package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.model.ValidationResult;
import com.pragma.loanalgorithms.domain.port.LoanRequestValidator;
import com.pragma.loanalgorithms.domain.port.RequestIndex;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Procesador optimizado de una sola pasada.
 *
 * La pertenencia, la primera aparición y el primer resultado se delegan en un
 * {@link RequestIndex}. Cada ejecución obtiene un índice limpio para evitar
 * que claves de corridas anteriores contaminen el lote actual.
 */
public final class LoanRequestBatchOptimizer {

    private static final String NULL_VALIDATION_RESULT =
            "El validador no devolvió un resultado para la solicitud.";
    private static final String MISSING_REQUEST_ID =
            "La solicitud fue reportada como válida pero no tiene un requestId utilizable.";
    private static final String INCONSISTENT_FIRST_RESULT =
            "El índice devolvió un primer resultado que no corresponde a la clave consultada.";

    private final LoanRequestValidator validator;
    private final Supplier<RequestIndex> requestIndexFactory;

    /**
     * Crea un procesador que obtiene un índice nuevo para cada lote.
     */
    public LoanRequestBatchOptimizer(LoanRequestValidator validator) {
        this(validator, SetMapRequestIndex::new);
    }

    /**
     * Crea un procesador sobre un índice suministrado por el llamador.
     * El índice se restablece antes de cada corrida.
     */
    public LoanRequestBatchOptimizer(
            LoanRequestValidator validator, RequestIndex requestIndex) {
        this(validator, reusableIndex(requestIndex));
    }

    public LoanRequestBatchOptimizer(
            RequestIndex requestIndex, LoanRequestValidator validator) {
        this(validator, requestIndex);
    }

    /**
     * Crea un procesador con una fábrica de índices. Es la opción preferida
     * cuando el mismo procesador se reutiliza para muchos lotes.
     */
    public LoanRequestBatchOptimizer(
            LoanRequestValidator validator, Supplier<RequestIndex> requestIndexFactory) {
        this.validator = Objects.requireNonNull(
                validator, "El validador de solicitudes no puede ser nulo.");
        this.requestIndexFactory = Objects.requireNonNull(
                requestIndexFactory, "La fábrica de índices no puede ser nula.");
    }

    /**
     * Procesa el lote en una pasada, manteniendo el orden y produciendo un
     * resultado por elemento. No modifica la colección de entrada.
     */
    public List<LoanRequestResult> processRequests(List<LoanRequest> requests) {
        Objects.requireNonNull(requests, "El lote de solicitudes no puede ser nulo.");

        RequestIndex requestIndex = Objects.requireNonNull(
                requestIndexFactory.get(), "La fábrica devolvió un índice nulo.");
        requestIndex.clear();

        return requests.stream()
                .map(request -> processOne(request, requestIndex))
                .toList();
    }

    /**
     * Ejecuta el algoritmo con un validador puntual y un índice nuevo.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, LoanRequestValidator requestValidator) {
        return new LoanRequestBatchOptimizer(requestValidator).processRequests(requests);
    }

    /**
     * Ejecuta el algoritmo con un índice puntual, útil en pruebas de paridad.
     */
    public List<LoanRequestResult> processRequests(
            List<LoanRequest> requests, RequestIndex requestIndex) {
        return new LoanRequestBatchOptimizer(validator, requestIndex).processRequests(requests);
    }

    /**
     * Alias breve para consumidores que nombran la operación como proceso.
     */
    public List<LoanRequestResult> process(List<LoanRequest> requests) {
        return processRequests(requests);
    }

    private LoanRequestResult processOne(LoanRequest request, RequestIndex requestIndex) {
        String requestId = request == null ? null : request.requestId();
        ValidationResult validation = validator.validate(request);

        if (validation == null) {
            return LoanRequestResult.invalid(requestId, NULL_VALIDATION_RESULT);
        }
        if (!validation.valid()) {
            return LoanRequestResult.invalid(requestId, validation.violations());
        }
        if (request == null || !request.isEligibleForDuplicateDetection()) {
            return LoanRequestResult.invalid(requestId, MISSING_REQUEST_ID);
        }

        String validRequestId = request.requestId();
        if (!requestIndex.addIfAbsent(validRequestId)) {
            verifyFirstResult(validRequestId, requestIndex);
            return LoanRequestResult.duplicate(validRequestId);
        }

        LoanRequestResult accepted = LoanRequestResult.accepted(validRequestId);
        requestIndex.putFirstResult(validRequestId, accepted);
        return accepted;
    }

    /**
     * La recuperación del primer resultado permite detectar índices que
     * reportan una repetición sin conservar la evidencia de la primera
     * aparición. El resultado de salida sigue siendo el duplicado contractual.
     */
    private void verifyFirstResult(String requestId, RequestIndex requestIndex) {
        Optional<LoanRequestResult> firstResult = requestIndex.getFirstResult(requestId);
        if (firstResult.isEmpty()) {
            return;
        }

        LoanRequestResult stored = firstResult.get();
        if (!requestId.equals(stored.requestId())) {
            throw new IllegalStateException(INCONSISTENT_FIRST_RESULT);
        }
    }

    private static Supplier<RequestIndex> reusableIndex(RequestIndex requestIndex) {
        RequestIndex requiredIndex = Objects.requireNonNull(
                requestIndex, "El índice de solicitudes no puede ser nulo.");
        return () -> requiredIndex;
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/domain/service/SetMapRequestIndex.java ===
package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.port.RequestIndex;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Índice mutable de una sola corrida. El conjunto responde pertenencia y
 * primera aparición en tiempo esperado O(1); el mapa conserva únicamente el
 * primer resultado asociado a cada clave. No debe compartirse entre lotes.
 */
public class SetMapRequestIndex implements RequestIndex {

    private final Set<String> seenRequestIds = new HashSet<>();
    private final Map<String, LoanRequestResult> firstResultsByRequestId = new HashMap<>();

    public SetMapRequestIndex() {
    }

    public SetMapRequestIndex(Collection<String> initialRequestIds) {
        if (initialRequestIds != null) {
            initialRequestIds.forEach(this::register);
        }
    }

    public boolean register(String requestId) {
        if (!isValidKey(requestId)) {
            return false;
        }
        return seenRequestIds.add(requestId);
    }

    public boolean register(LoanRequest request) {
        return request != null
                && request.isEligibleForDuplicateDetection()
                && register(request.requestId());
    }

    public boolean add(String requestId) {
        return register(requestId);
    }

    public boolean add(LoanRequest request) {
        return register(request);
    }

    public boolean addRequest(LoanRequest request) {
        return register(request);
    }

    public boolean registerIfAbsent(String requestId) {
        return register(requestId);
    }

    public boolean registerIfAbsent(LoanRequest request) {
        return register(request);
    }

    public boolean addIfAbsent(String requestId) {
        return register(requestId);
    }

    public boolean addIfAbsent(LoanRequest request) {
        return register(request);
    }

    public boolean markAsSeen(String requestId) {
        return register(requestId);
    }

    public boolean markAsSeen(LoanRequest request) {
        return register(request);
    }

    public boolean tryRegister(String requestId) {
        return register(requestId);
    }

    public boolean tryRegister(LoanRequest request) {
        return register(request);
    }

    public boolean isFirstOccurrence(String requestId) {
        return register(requestId);
    }

    public boolean isFirstOccurrence(LoanRequest request) {
        return register(request);
    }

    public boolean contains(String requestId) {
        return isValidKey(requestId) && seenRequestIds.contains(requestId);
    }

    public boolean contains(LoanRequest request) {
        return request != null
                && request.isEligibleForDuplicateDetection()
                && contains(request.requestId());
    }

    public boolean hasSeen(String requestId) {
        return contains(requestId);
    }

    public boolean hasSeen(LoanRequest request) {
        return contains(request);
    }

    public boolean alreadySeen(String requestId) {
        return contains(requestId);
    }

    public void storeFirstResult(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        firstResultsByRequestId.putIfAbsent(requestId, requiredResult);
    }

    public void storeFirstResult(LoanRequestResult result) {
        LoanRequestResult requiredResult = requireResult(result);
        storeFirstResult(requiredResult.requestId(), requiredResult);
    }

    public void saveFirstResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void saveFirstResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public void putFirstResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void putFirstResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public void registerResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void registerResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public boolean addFirstResult(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        return firstResultsByRequestId.putIfAbsent(requestId, requiredResult) == null;
    }

    public boolean addFirstResult(LoanRequestResult result) {
        LoanRequestResult requiredResult = requireResult(result);
        return addFirstResult(requiredResult.requestId(), requiredResult);
    }

    public LoanRequestResult putIfAbsent(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        LoanRequestResult existing = firstResultsByRequestId.putIfAbsent(requestId, requiredResult);
        return existing == null ? requiredResult : existing;
    }

    public LoanRequestResult keepFirst(String requestId, LoanRequestResult result) {
        return putIfAbsent(requestId, result);
    }

    public Optional<LoanRequestResult> findFirstResult(String requestId) {
        if (!isValidKey(requestId)) {
            return Optional.empty();
        }
        return Optional.ofNullable(firstResultsByRequestId.get(requestId));
    }

    public Optional<LoanRequestResult> findFirstResult(LoanRequest request) {
        if (request == null || !request.isEligibleForDuplicateDetection()) {
            return Optional.empty();
        }
        return findFirstResult(request.requestId());
    }

    public Optional<LoanRequestResult> firstResult(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> firstResult(LoanRequest request) {
        return findFirstResult(request);
    }

    public Optional<LoanRequestResult> getFirstResult(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> getFirstResult(LoanRequest request) {
        return findFirstResult(request);
    }

    public Optional<LoanRequestResult> firstResultFor(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> resultFor(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> getResult(String requestId) {
        return findFirstResult(requestId);
    }

    public int size() {
        return seenRequestIds.size();
    }

    public int seenCount() {
        return seenRequestIds.size();
    }

    public int indexedCount() {
        return seenRequestIds.size();
    }

    public int resultCount() {
        return firstResultsByRequestId.size();
    }

    public boolean isEmpty() {
        return seenRequestIds.isEmpty() && firstResultsByRequestId.isEmpty();
    }

    public Set<String> seenRequestIds() {
        return Set.copyOf(seenRequestIds);
    }

    public Set<String> seen() {
        return seenRequestIds();
    }

    public Set<String> getSeenRequestIds() {
        return seenRequestIds();
    }

    public Map<String, LoanRequestResult> firstResults() {
        return Map.copyOf(firstResultsByRequestId);
    }

    public Map<String, LoanRequestResult> getFirstResults() {
        return firstResults();
    }

    public Set<String> snapshotSeenRequestIds() {
        return seenRequestIds();
    }

    public Map<String, LoanRequestResult> snapshotFirstResults() {
        return firstResults();
    }

    public void clear() {
        seenRequestIds.clear();
        firstResultsByRequestId.clear();
    }

    private static boolean isValidKey(String requestId) {
        return requestId != null && !requestId.isBlank();
    }

    private static void requireValidKey(String requestId) {
        if (!isValidKey(requestId)) {
            throw new IllegalArgumentException(
                    "El requestId del índice no puede ser nulo ni blank.");
        }
    }

    private static LoanRequestResult requireResult(LoanRequestResult result) {
        return Objects.requireNonNull(
                result, "El primer resultado del índice no puede ser nulo.");
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/infrastructure/adapter/in/web/LoanProcessingController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loanalgorithms.infrastructure.adapter.in.web;

import com.pragma.loanalgorithms.application.service.LoanRequestProcessingService;
import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * Adaptador de entrada HTTP. Su responsabilidad es traducir el contrato REST
 * al caso de uso de aplicación, sin incorporar reglas de validación,
 * duplicados, indexación ni cálculos de rendimiento.
 */
@RestController
@RequestMapping(path = "/api/v1/loan-requests", produces = MediaType.APPLICATION_JSON_VALUE)
public class LoanProcessingController {

    private final LoanRequestProcessingService processingService;

    public LoanProcessingController(LoanRequestProcessingService processingService) {
        this.processingService = Objects.requireNonNull(
                processingService, "El caso de uso de procesamiento es obligatorio.");
    }

    @PostMapping(path = "/baseline", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LoanRequestResult>> processBaseline(
            @RequestBody List<LoanRequest> requests) {
              throw new UnsupportedOperationException("TODO(reto): processBaseline");
            }

    @PostMapping(path = "/optimized", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LoanRequestResult>> processOptimized(
            @RequestBody List<LoanRequest> requests) {
              throw new UnsupportedOperationException("TODO(reto): processOptimized");
            }

    public ResponseEntity<List<LoanRequestResult>> baseline(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): baseline");
    }

    public ResponseEntity<List<LoanRequestResult>> optimized(List<LoanRequest> requests) {
      throw new UnsupportedOperationException("TODO(reto): optimized");
    }

    protected LoanRequestProcessingService processingService() {
        return processingService;
    }

    private static ResponseEntity<List<LoanRequestResult>> pendingImplementation() {
      throw new UnsupportedOperationException("TODO(reto): pendingImplementation");
    }
}

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/application/port/out/JmeterResultSource.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/application/port/out/JmeterResultsParser.java ===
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

// === ARCHIVO: src/main/resources/application.yml ===
# Configuracion de arranque del servicio de algoritmos de prestamos.
# El nucleo no usa base de datos: el procesamiento de lotes y el analisis JTL
# se ejecutan en memoria, por lo que no hay datasource ni migraciones.
server:
  port: 8080

spring:
  application:
    name: loan-algorithms

management:
  endpoints:
    web:
      exposure:
        # Solo salud e informacion quedan expuestas en la API publica.
        include: health,info
  endpoint:
    health:
      # El detalle permite diagnosticar el estado durante las corridas de estres.
      show-details: always
      probes:
        # Habilita liveness y readiness para smoke tests y orquestadores.
        enabled: true
  info:
    env:
      enabled: true

info:
  app:
    name: "${spring.application.name}"
    description: Procesamiento y optimizacion de lotes de solicitudes de prestamos
    domain: solicitudes de prestamos y analisis JTL de JMeter

logging:
  level:
    root: INFO
    com.pragma.loanalgorithms: INFO
  pattern:
    console: "%d{yyyy-MM-dd'T'HH:mm:ss.SSSXXX} %-5level [%thread] %logger{36} - %msg%n"

// === ARCHIVO: src/main/java/com/pragma/loanalgorithms/LoanAlgorithmsApplication.java ===
package com.pragma.loanalgorithms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class LoanAlgorithmsApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(LoanAlgorithmsApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                SpringApplication.run(LoanAlgorithmsApplication.class, args);

        LOGGER.info(
                "Aplicación {} iniciada correctamente con {} beans registrados.",
                context.getApplicationName(),
                context.getBeanDefinitionCount());
    }
}
```
