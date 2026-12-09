# Proyecto Final — Simulador Red Social (Instagram)

**Universidad Nacional Autónoma de México (UNAM)**  
**Facultad de Ingeniería — Ingeniería Eléctrica Electrónica**  
**Asignatura:** Modelos de Programación Orientada a Objetos (MPOO)  
**Grupo:** 1  
**Docente:** Ing. Miguel Ángel Ramírez Castillo (`@migramcas`)  
**Fecha de entrega:** 8 de diciembre de 2026  

---

## Portada e Información General

| Campo | Detalle |
| --- | --- |
| **Institución** | Universidad Nacional Autónoma de México — Facultad de Ingeniería |
| **Carrera** | Ingeniería Eléctrica Electrónica |
| **Asignatura** | Modelos de Programación Orientada a Objetos |
| **Nombre del proyecto** | Simulador Red Social (Instagram) — API REST (`com.insta`) |
| **Grupo** | Grupo 1 |
| **Docente** | Miguel Ángel Ramírez Castillo (`@migramcas`) |
| **Integrantes y roles** | • **Giovanni Gabriel de Jesús Carranza** (`@giovannidejesus479-rgb`) — Líder Técnico<br>• **Salinas Luciano Ludwin Cadmiel** (`@ludwincadmielsalinasluciano`) — Analista de Requerimientos y Responsable de Documentación<br>• **Ramírez Velázquez Carlos** (`@ElCharlzzz`) — Responsable de Pruebas |
| **Periodo de desarrollo** | 3 de noviembre de 2026 al 8 de diciembre de 2026 |
| **Repositorio GitHub** | `https://github.com/giovannidejesus479-rgb/Proyecto-final-insta` (compartido con `@migramcas`) |
| **Tecnologías utilizadas** | Java 25 (OpenJDK 25.0.2), Spring Boot 4.2.0 (`spring-boot-starter-webmvc` + `spring-boot-starter-validation`), Apache Maven 3.9 (`pom.xml` / `./mvnw`), Postman, Git / GitHub |

### Descripción breve

**Simulador Red Social (Instagram)** es una API REST desarrollada en **Java 25** con **Spring Boot** y **Maven** que modela el backend de una cuenta única de red social (`com.insta`). El sistema permite administrar el perfil activo y gestionar el ciclo de vida completo de tres tipos de publicaciones: **Notas de texto**, **Posts de imagen** y **Reels de video**. Más allá de almacenar registros, la solución implementa un **Modelo de Dominio Rico (*Rich Model*)** libre de anotaciones de framework y sin ramificaciones por tipo (`instanceof`, `if` o `switch`) dentro del dominio, aplicando jerarquías selladas (`sealed`/`final`), *Template Method*, polimorfismo puro, *Factory Pattern*, inversión de dependencias y concurrencia segura en memoria.

---

## Tabla de Contenido

1. [Objetivos y Alcance](#1-objetivos-y-alcance)
2. [Organización, Roles y Reparto de Tareas](#2-organización-roles-y-reparto-de-tareas)
3. [Cronograma de Actividades](#3-cronograma-de-actividades)
4. [Minutas de Reuniones](#4-minutas-de-reuniones)
5. [Especificación de Requerimientos](#5-especificación-de-requerimientos)
6. [Diagramas UML](#6-diagramas-uml)
7. [Documento Técnico Final](#7-documento-técnico-final)
8. [Reflexiones Individuales](#8-reflexiones-individuales)

---

## 1. Objetivos y Alcance

### 1.1 Planteamiento del problema, contexto, usuarios y necesidad

En las plataformas sociales contemporáneas —como Instagram— conviven distintos formatos de contenido digital (notas de texto, fotografías y videos cortos o *reels*). Cada formato posee reglas de validación particulares, métricas de interacción distintas (por ejemplo, las visualizaciones solo aplican a video) y ponderaciones propias para determinar qué contenido gana visibilidad dentro de un *feed*.

En muchos desarrollos académicos iniciales se cae en el antipatrón de **Modelo Anémico (*Anemic Domain Model*)**: clases que únicamente contienen atributos, *getters* y *setters*, delegando toda la lógica condicional (`if (tipo.equals("VIDEO"))` o `instanceof`) a servicios monolíticos. Este enfoque acopla fuertemente las capas, dificulta incorporar nuevas reglas de negocio y contradice los pilares de la Programación Orientada a Objetos (POO).

**Contexto y usuarios objetivo:**
- **Usuario creador / administrador de cuenta:** gestiona los datos de su perfil único, publica contenido de texto, imagen o video, interactúa con publicaciones activas (me gusta, comentarios, compartidos, visualizaciones), archiva/desarchiva contenido y consulta su *feed*, ranking de relevancia y publicaciones virales.
- **Consumidor técnico / evaluador (Postman / cURL):** valida de forma reproducible mediante peticiones HTTP REST tanto las operaciones exitosas como el manejo estructurado de errores de negocio y de formato.

**Necesidad a resolver:** Diseñar e implementar un backend modular, verificable y seguro para múltiples hilos que demuestre cómo los mecanismos de la POO moderna en Java 25 resuelven de manera elegante la validación de contenido heterogéneo, el cálculo polimórfico de relevancia, la clasificación automática de estados y el rechazo controlado de operaciones no soportadas.

### 1.2 Objetivo general

Diseñar, desarrollar, probar y documentar colaborativamente una API REST funcional en Java 25 con Spring Boot que simule el motor de publicaciones y *feed* de una red social estilo Instagram, fundamentada en un **Modelo de Dominio Rico** con estricta separación de responsabilidades, principios SOLID y patrones de diseño justificados.

### 1.3 Objetivos específicos medibles

1. **Modelar un dominio puro (`com.insta.model`)** sin dependencias de Spring, integrado por 11 tipos Java que incorporen una jerarquía sellada (`sealed abstract class Publicacion` con exactamente tres subclases `final`), *Template Method* en `publicar()` y cero usos de `instanceof` o `switch` por tipo dentro del dominio.
2. **Aislar la persistencia y configuración** mediante interfaces de repositorio (`PublicacionRepository`, `PerfilRepository`) con implementaciones en memoria seguras para concurrencia (`ConcurrentHashMap`, `AtomicLong`, `AtomicReference`) inyectadas explícitamente en `AppConfig`.
3. **Exponer 16 endpoints REST documentados** bajo `/api/perfil`, `/api/publicaciones` y `/api/feed`, con validación declarativa de contratos JSON (Jakarta Validation) y manejo global de excepciones estandarizado (`400 Bad Request` y `404 Not Found`).
4. **Garantizar trazabilidad y validación integral** mediante control de versiones en GitHub (flujo `main` → `develop` → `feature/*` con Pull Requests revisados) y una batería verificable de casos de prueba en Postman que cubra escenarios exitosos, transiciones de estado (`RECHAZADA`, `PUBLICADA`, `DESTACADA`, `VIRAL`) y errores controlados.

### 1.4 Funcionalidades incluidas, exclusiones y restricciones

#### Funcionalidades incluidas
- Consulta y actualización de un perfil único (`username` inmutable, `nombre` y `biografia` editables).
- Creación polimórfica de publicaciones de tipo `TEXTO`, `IMAGEN` (`JPG`, `PNG`, `WEBP`) y `VIDEO` (con duración y visualizaciones iniciales).
- Evaluación automática de validez de contenido, cálculo de relevancia ponderada por tipo y clasificación en `RECHAZADA`, `PUBLICADA`, `DESTACADA` o `VIRAL`.
- Interacciones en tiempo real sobre publicaciones válidas: dar/quitar *me gusta*, agregar comentarios con autor opcional y límite de 200 caracteres, compartir y registrar visualizaciones (exclusivo de video).
- Archivado y desarchivado de publicaciones (retirándolas y reintegrándolas al *feed* sin perder sus datos ni métricas) y eliminación permanente.
- Consultas del *feed*: listado completo activo, ranking descendente por relevancia con desempate estable por orden de inserción y filtro de publicaciones `VIRAL`.
- Manejo uniforme de errores en formato JSON `{ "codigo": "...", "mensaje": "..." }`.

#### Exclusiones (fuera de alcance)
- Gestión de múltiples cuentas, registro/login de usuarios, JWT u OAuth2.
- Interfaz gráfica web o aplicación móvil (frontend); la demostración se realiza vía API REST reproducible (Postman / cURL).
- Almacenamiento binario real de archivos multimedia (imágenes/videos) o CDN externo.
- Persistencia en base de datos relacional/NoSQL externa (se justifica persistencia en memoria thread-safe en la Sección 7.4).
- Sistema de seguidores, mensajería directa, historias efímeras o notificaciones push.

#### Restricciones técnicas y académicas
- Desarrollo en **Java 25** con **Spring Boot** y construcción con **Apache Maven**.
- Prohibición de utilizar `instanceof`, `if` o `switch` discriminando subclases dentro de `com.insta.model`.
- Participación directa en código de los tres integrantes, respaldada por ramas independientes y Pull Requests en GitHub.

### 1.5 Criterios de aceptación verificables

| ID | Criterio de aceptación | Mecanismo de verificación |
| --- | --- | --- |
| **CA-01** | El proyecto compila y arranca sin errores mediante `mvn spring-boot:run` exponiendo la API en el puerto configurado (`8080`). | Ejecución en consola local y consulta `GET /api/perfil`. |
| **CA-02** | Crear publicaciones válidas de `TEXTO`, `IMAGEN` y `VIDEO` devuelve `201 Created`, calcula la relevancia según su fórmula específica y asigna el estado correcto (`PUBLICADA`, `DESTACADA` o `VIRAL`). | Casos de prueba en Postman comprobando campos `relevancia`, `estado` y `descripcion`. |
| **CA-03** | Una publicación con contenido inválido (p. ej. texto < 10 caracteres, formato nulo en imagen o video > 600 s) se clasifica como `RECHAZADA` con relevancia `0.0` y rechaza interacciones posteriores con HTTP `400` (`PUBLICACION_RECHAZADA`). | Petición `POST /api/publicaciones` + intento de `POST /api/publicaciones/{id}/like`. |
| **CA-04** | Invocar `POST /api/publicaciones/{id}/visualizacion` incrementa `visualizaciones` y recalcula relevancia en un `VIDEO`, pero devuelve HTTP `400` (`OPERACION_NO_SOPORTADA`) en `TEXTO` o `IMAGEN` sin usar `instanceof`. | Pruebas en Postman sobre IDs de cada tipo e inspección del código fuente de `Publicacion` y `PublicacionVideo`. |
| **CA-05** | `GET /api/feed/ranking` ordena de mayor a menor relevancia preservando el orden de inserción en empates; `GET /api/feed/virales` retorna solo publicaciones con `relevancia >= 300`; archivar retira del feed y desarchivar reincorpora. | Secuencia de peticiones Postman sobre `/api/feed`, `/ranking`, `/virales`, `/archivar` y `/desarchivar`. |
| **CA-06** | Toda petición con ID inexistente responde `404 Not Found` (`PUBLICACION_NO_ENCONTRADA`), y toda petición con JSON inválido o incumplimiento de `@Valid` responde `400 Bad Request` (`JSON_INVALIDO` / `SOLICITUD_INVALIDA`). | Pruebas negativas en Postman y verificación en `GlobalExceptionHandler`. |

---

## 2. Organización, Roles y Reparto de Tareas

### 2.1 Asignación de roles

Los lineamientos definen cuatro roles de coordinación (*Analista de requerimientos*, *Líder técnico*, *Responsable de pruebas* y *Responsable de documentación*). Al ser un equipo de **tres integrantes**, se justificó la acumulación de **Analista de Requerimientos + Responsable de Documentación** en un mismo integrante debido a la estrecha sinergia entre definir el alcance/contratos DTO y mantener sincronizados los requerimientos, diagramas UML y documentación técnica final. Ningún rol eximió de programar: cada estudiante asumió un módulo de código completo con su propia rama de trabajo.

| Integrante | Rol asignado | Responsabilidades de coordinación | Responsabilidad técnica de código |
| --- | --- | --- | --- |
| **Giovanni Gabriel de Jesús Carranza** | **Líder Técnico** | Coordinar arquitectura, decisiones técnicas, consistencia del modelo de dominio, configuración base del repositorio y revisión de Pull Requests. | **Módulo Base** (`pom.xml`, `InstaApplication.java`, `application.properties`, `.gitignore`) y **Módulo 1** (`com.insta.model`, 11 archivos Java). |
| **Salinas Luciano Ludwin Cadmiel** | **Analista de Requerimientos y Responsable de Documentación** | Identificar necesidades, delimitar alcance y requerimientos, coordinar diagramas UML, minutas y documento técnico final. | **Módulo 2** (`com.insta.repository`, `com.insta.config`, `com.insta.exception`, `com.insta.dto`, 14 archivos Java). |
| **Ramírez Velázquez Carlos** | **Responsable de Pruebas** | Diseñar escenarios de prueba en Postman, validar requerimientos y manejo de errores, reportar defectos y verificar correcciones. | **Módulo 3** (`com.insta.service`, `com.insta.controller`, `README.md` y colección/escenarios de pruebas en Postman, 6 archivos Java + docs). |

### 2.2 Matriz de reparto de actividades y entregables

| Módulo / Actividad | Responsable | Rama Git | Paquetes / Archivos asignados | Dependencia | Entregable | Estado | Evidencia técnica |
| --- | --- | --- | --- | --- | --- | --- | --- |
| **Módulo Base:** Configuración inicial Maven y Spring Boot | Giovanni Gabriel de Jesús Carranza (`@giovannidejesus479-rgb`) | `main` → `develop` | `pom.xml`, `InstaApplication.java`, `application.properties`, `.gitignore`, `mvnw` | Ninguna (Paso 0) | Estructura base compilable | Completado | Commit `9ae4007` y rama `develop` |
| **Análisis de alcance y requerimientos** | Salinas Luciano Ludwin Cadmiel (`@ludwincadmielsalinasluciano`) | `develop` / docs | Especificación RF-01..RF-17, RNF-01..RNF-06 | Paso 0 | Matriz de requerimientos y criterios de aceptación | Completado | Sección 5 del trabajo escrito y Minuta #1 |
| **Módulo 1:** Modelo de dominio rico (`model`) | Giovanni Gabriel de Jesús Carranza (`@giovannidejesus479-rgb`) | `feature/modulo-dominio` | `com.insta.model` (11 archivos: `Publicable`, `Publicacion`, `PublicacionTexto`, `PublicacionImagen`, `PublicacionVideo`, `FormatoImagen`, `EstadoPublicacion`, `Perfil`, `Comentario`, `ResultadoPublicacion`, `Feed`) | Solo Base | Clases de dominio puro + reglas POO | Completado | **PR #2** (`65d989e` → merge `d005f5f` por `@ludwincadmielsalinasluciano`) |
| **Módulo 2:** Repositorios, Config, Excepciones y DTOs | Salinas Luciano Ludwin Cadmiel (`@ludwincadmielsalinasluciano`) | `feature/modulo-infraestructura-contratos` | `com.insta.repository` (4), `com.insta.config` (1), `com.insta.exception` (3), `com.insta.dto` (6) — 14 archivos | Requiere Módulo 1 en `develop` | Persistencia thread-safe, DI en `AppConfig`, manejador global y contratos JSON | Completado | **PR #1** (5 commits: `8533741`..`1088f8d` → merge `159b055` por `@giovannidejesus479-rgb`) |
| **Módulo 3:** Servicios, Factory, Controladores REST, `README.md` y Postman | Ramírez Velázquez Carlos (`@ElCharlzzz`) | `feature/modulo-servicios-api` | `com.insta.service` (3), `com.insta.controller` (3), `README.md`, `docs/insta-api.postman_collection.json` — 6 archivos Java + docs | Requiere Módulos 1 y 2 en `develop` | 16 endpoints REST, `PublicacionFactory`, `README.md` y colección Postman (23 pruebas) | Completado | **PR #3** (`452b873`) y **PR #4** (`775d92f`) fusionados en `develop` |
| **Pruebas integrales, correcciones y paso a producción** | Equipo completo (`@ElCharlzzz`, `@giovannidejesus479-rgb`, `@ludwincadmielsalinasluciano`) | `develop` → `main` | Corrección de `PublicacionController` (`a5ed381`), restauración `model` (`1f06423`), validación `mvn clean test` y colección Postman | Todos los módulos en `develop` | `BUILD SUCCESS` (32 clases Java, 1/1 test Spring Boot) y **PR #5** (`develop` → `main`) | Completado | Commits `a5ed381`, `1f06423`, **PR #5** (`develop` → `main`) |
| **Diagramas UML, minutas y trabajo escrito final** | Salinas Luciano Ludwin Cadmiel (`@ludwincadmielsalinasluciano`) | Documentación entregable | Diagramas UML (`.png` / `.mmd`), documento Word y Markdown | Todos los módulos integrados | Entregable escrito completo y sincronizado con código final | Completado | Documento final + carpeta `diagramas/` |

### 2.3 Flujo de trabajo en GitHub

Para cumplir con las buenas prácticas de colaboración del curso (y compartir el repositorio `https://github.com/giovannidejesus479-rgb/Proyecto-final-insta` con `@migramcas`), se adoptó un flujo basado en **Git Flow simplificado**:
- **`main`**: rama estable de entrega/producción; recibe la versión final probada mediante el **PR #5 (`develop` → `main`)**.
- **`develop`**: rama de integración donde convergieron los tres módulos mediante Pull Requests con revisión cruzada: **PR #2** (`feature/modulo-dominio`, revisado/fusionado por `@ludwincadmielsalinasluciano`), **PR #1** (`feature/modulo-infraestructura-contratos` con 5 commits atómicos, revisado/fusionado por `@giovannidejesus479-rgb`), y **PR #3 / PR #4** (`feature/modulo-servicios-api`, integrando servicios, controladores, `README.md` y la colección de Postman).
- **Verificación continua:** tras la integración completa en `develop` (`1f06423`), se comprobó la compilación de las 32 clases Java bajo Java 25 / Spring Boot 4.2.0 y la ejecución exitosa de `mvn clean test` (`InstaApplicationTests.contextLoads()` → `BUILD SUCCESS`).

---

## 3. Cronograma de Actividades

El proyecto se planificó y ejecutó en cinco semanas comprendidas entre el **3 de noviembre y el 8 de diciembre de 2026**.

![Diagrama de Gantt del proyecto](diagramas/05_cronograma_gantt.png)

### Tabla semanal de planeación y ejecución

| Semana | Fechas | Fases / Actividades | Responsable(s) | Entregables |
| --- | --- | --- | --- | --- |
| **Semana 1** | 3 – 9 nov 2026 | Definición de problemática, alcance, exclusiones y roles. Levantamiento inicial de requerimientos (`RF` y `RNF`). Inicio del diseño conceptual del dominio rico y fórmulas de relevancia. | Equipo completo / Ludwin (Requerimientos) / Giovanni (Diseño dominio) | Acta de arranque (Minuta #1), lista de requerimientos v1, propuesta de entidades y reglas de negocio. |
| **Semana 2** | 10 – 16 nov 2026 | Elaboración de diagramas UML preliminares (clases y secuencia). Setup inicial del repositorio (`main` → `develop`, `pom.xml`, `InstaApplication.java`, `application.properties`, `.gitignore`). Inicio de implementación del **Módulo 1 (`com.insta.model`)**. | Giovanni (Base + Módulo 1) / Ludwin (Diagramas UML v1) | Repositorio inicializado y compartido con `@migramcas`, Diagrama de Clases v1, avance de clases selladas y `Feed`. |
| **Semana 3** | 17 – 23 nov 2026 | Finalización e integración vía PR del **Módulo 1** en `develop`. Implementación del **Módulo 2** (`repository` thread-safe, `AppConfig`, `exception` y `dto` con Jakarta Validation). Revisión de contratos entre dominio y DTOs. | Giovanni (cierre Módulo 1) / Ludwin (Módulo 2) | PR #1 fusionado en `develop` (11 archivos de `model`), desarrollo y PR #2 de los 14 archivos de infraestructura y contratos. |
| **Semana 4** | 24 – 30 nov 2026 | Integración del **Módulo 2** en `develop`. Implementación del **Módulo 3** (`PublicacionFactory`, `PerfilService`, `FeedService`, `PerfilController`, `PublicacionController`, `FeedController`) y borrador del `README.md`. Diseño de la colección de pruebas en Postman. | Carlos (Módulo 3 + Postman) / Giovanni (revisión técnica) | PR #3 (`feature/modulo-servicios-api` → `develop`), 16 endpoints REST operativos y casos de prueba base. |
| **Semana 5** | 1 – 8 dic 2026 | Ejecución exhaustiva de pruebas de integración y casos borde en Postman; corrección de defectos (regla de bloqueo en `RECHAZADA`, ajuste de tipos genéricos `ResponseEntity<Map<String, String>>`). Actualización de diagramas UML finales, redacción del documento escrito, reflexiones individuales, merge final a `main` y preparación de sustentación. | Carlos (Pruebas y fixes) / Ludwin (Documento final y UML) / Equipo completo (Revisión y exposición) | Código estable en `main`, `README.md` final, Trabajo Escrito (`.docx` y `.md`), diagramas finales y demostración lista para el 8 de diciembre. |

---

## 4. Minutas de Reuniones

Las siguientes minutas registran la toma de decisiones técnicas y organizativas a lo largo de las cinco semanas, garantizando trazabilidad directa con el código final.

### Minuta #1 — Arranque del proyecto, alcance y asignación de roles
- **Fecha:** 3 de noviembre de 2026
- **Participantes:** Giovanni Gabriel de Jesús Carranza, Salinas Luciano Ludwin Cadmiel, Ramírez Velázquez Carlos
- **Propósito:** Definir la problemática a resolver, delimitar el alcance de la API REST y formalizar el reparto de roles y módulos.
- **Temas tratados:**
  1. Revisión detallada de los lineamientos de MPOO: énfasis en *Rich Model*, prohibición de modelos anémicos y necesidad de que todos los integrantes programen.
  2. Elección del dominio: simulador backend de una cuenta única de Instagram (`com.insta`) con publicaciones heterogéneas (Texto, Imagen y Video), interacciones y ranking de *feed*.
  3. Distribución de los cuatro roles entre los tres integrantes y definición de dependencias entre ramas Git.
- **Acuerdos:**
  - Se utilizará **Java 25**, **Spring Boot**, **Apache Maven** y **Postman** para verificación reproducible (sin frontend).
  - Giovanni asume **Líder Técnico** (Base + Módulo 1 `model`), Ludwin asume **Analista de Requerimientos y Documentación** (Módulo 2 `repository`, `config`, `exception`, `dto`), y Carlos asume **Responsable de Pruebas** (Módulo 3 `service`, `controller`, `README.md` y Postman).
  - Todo el dominio quedará libre de anotaciones de Spring y sin `instanceof` ni `switch` por tipo.
- **Próximos pasos y responsables:**
  - Ludwin: redactar especificación preliminar de requerimientos (`RF` / `RNF`) antes del 9 de noviembre.
  - Giovanni: preparar el setup base en GitHub (`main` → `develop`) y el esqueleto del modelo de dominio.
  - Carlos: definir los escenarios de prueba clave que la API deberá superar.
- **Fecha de seguimiento:** 10 de noviembre de 2026.

---

### Minuta #2 — Diseño del Modelo de Dominio Rico y acuerdos de POO
- **Fecha:** 10 de noviembre de 2026
- **Participantes:** Giovanni Gabriel de Jesús Carranza, Salinas Luciano Ludwin Cadmiel, Ramírez Velázquez Carlos
- **Propósito:** Validar el diseño de `com.insta.model`, las fórmulas de relevancia y los diagramas UML iniciales antes de iniciar la codificación masiva.
- **Temas tratados:**
  1. Definición de `Publicacion` como `sealed abstract class` que implementa `Publicable` y restringe herencia mediante `permits PublicacionTexto, PublicacionImagen, PublicacionVideo`.
  2. Aplicación de *Template Method* en `public final ResultadoPublicacion publicar()` para asegurar un algoritmo uniforme: validar datos generales + contenido → calcular relevancia → clasificar en `RECHAZADA`, `PUBLICADA` (<100), `DESTACADA` (100–299.99) o `VIRAL` (≥300).
  3. Estrategia polimórfica para `registrarVisualizacion()`: comportamiento por defecto con `UnsupportedOperationException` en `Publicacion` y sobrescritura únicamente en `PublicacionVideo`.
  4. Desacoplamiento de `Feed` mediante la interfaz `Publicable` y sincronización para concurrencia.
- **Acuerdos:**
  - Aprobar las fórmulas de relevancia ponderada: Texto (`L + 3C + 5S`), Imagen (`2L + 3C + 5S`) y Video (`2L + 4C + 6S + V/100`).
  - Mantener `ResultadoPublicacion` como objeto inmutable que capture el resultado de cada evaluación con su marca de tiempo (`fechaProcesamiento`).
  - Crear la rama `feature/modulo-dominio` a partir de `develop`.
- **Próximos pasos y responsables:**
  - Giovanni: implementar las 11 clases de `com.insta.model` y abrir PR #1 hacia `develop`.
  - Ludwin: actualizar el Diagrama de Clases UML v1 y preparar el diseño de DTOs y repositorios en memoria.
  - Carlos: mapear los endpoints REST necesarios a partir de los métodos del dominio.
- **Fecha de seguimiento:** 18 de noviembre de 2026.

---

### Minuta #3 — Integración del Módulo 1 y definición de infraestructura y contratos (Módulo 2)
- **Fecha:** 18 de noviembre de 2026
- **Participantes:** Giovanni Gabriel de Jesús Carranza, Salinas Luciano Ludwin Cadmiel, Ramírez Velázquez Carlos
- **Propósito:** Revisar el PR del Módulo 1 (`com.insta.model`) y alinear los contratos de `repository`, `config`, `exception` y `dto`.
- **Temas tratados:**
  1. Revisión de código de `com.insta.model`: se confirmó que no existen anotaciones de Spring ni ramificaciones por tipo en el dominio y que `getListaComentarios()` devuelve `Collections.unmodifiableList`.
  2. Elección de persistencia en memoria *thread-safe*: `ConcurrentHashMap` + `AtomicLong` para publicaciones y comentarios, y `AtomicReference<Perfil>` para el perfil único, con un perfil inicial precargado (`"mi_perfil"`).
  3. Inyección explícita en `AppConfig` (`@Configuration` / `@Bean`) en lugar de acoplar anotaciones `@Repository` o `@Component` al modelo.
  4. Uso de Java `record` en los DTOs de respuesta (`PublicacionResponse`, `PerfilResponse`, `ComentarioResponse`) y validaciones Jakarta (`@NotBlank`, `@Min`, `@Size`) en los DTOs de entrada.
- **Acuerdos:**
  - Fusionar `feature/modulo-dominio` en `develop`.
  - Estandarizar todas las respuestas de error en `GlobalExceptionHandler` con el formato `{ "codigo": "...", "mensaje": "..." }`, mapeando `UnsupportedOperationException` a HTTP `400` (`OPERACION_NO_SOPORTADA`).
  - Iniciar `feature/modulo-infraestructura-contratos` sobre el último commit de `develop`.
- **Próximos pasos y responsables:**
  - Ludwin: concluir los 14 archivos del Módulo 2 y abrir PR #2 para revisión de Giovanni.
  - Carlos: preparar la estructura de `PublicacionFactory`, `FeedService`, `PerfilService` y los tres controladores.
- **Fecha de seguimiento:** 26 de noviembre de 2026.

---

### Minuta #4 — Integración del Módulo 2 y construcción de servicios y API REST (Módulo 3)
- **Fecha:** 26 de noviembre de 2026
- **Participantes:** Giovanni Gabriel de Jesús Carranza, Salinas Luciano Ludwin Cadmiel, Ramírez Velázquez Carlos
- **Propósito:** Integrar infraestructura/contratos en `develop` y coordinar la implementación de la capa de servicios y controladores REST.
- **Temas tratados:**
  1. Revisión y aprobación de PR #2 (`feature/modulo-infraestructura-contratos`).
  2. Diseño de `PublicacionFactory`: único punto autorizado para traducir el campo `tipo` del JSON (`TEXTO`, `IMAGEN`, `VIDEO`) a la subclase concreta, lanzando `BusinessException("TIPO_INVALIDO")` o `BusinessException("FORMATO_INVALIDO")` ante valores desconocidos.
  3. Regla de negocio en `FeedService`: impedir interacciones (likes, comentarios, compartidos, visualizaciones) sobre publicaciones en estado `RECHAZADA`, y asegurar que al archivar una publicación se retire de `Feed` sin eliminarla del repositorio.
  4. Definición de los 16 endpoints repartidos en `PerfilController`, `PublicacionController` y `FeedController`.
- **Acuerdos:**
  - Fusionar Módulo 2 en `develop` y crear `feature/modulo-servicios-api`.
  - En `agregarComentario`, si el campo `autor` viene vacío en el JSON, tomar automáticamente el `username` del perfil activo.
  - Si se interactúa con una publicación archivada (cuando no está rechazada), persistir el cambio sin volver a insertarla en el `Feed` activo hasta que se invoque `PATCH /{id}/desarchivar`.
- **Próximos pasos y responsables:**
  - Carlos: implementar los 6 archivos Java del Módulo 3, redactar el `README.md` y ejecutar la primera ronda de pruebas en Postman.
  - Giovanni: revisar PR #3 y verificar cumplimiento de arquitectura limpia.
  - Ludwin: comenzar la integración del trabajo escrito y los diagramas de secuencia definitivos.
- **Fecha de seguimiento:** 4 de diciembre de 2026.

---

### Minuta #5 — Validación integral en Postman, corrección de defectos y cierre de entrega
- **Fecha:** 4 de diciembre de 2026
- **Participantes:** Giovanni Gabriel de Jesús Carranza, Salinas Luciano Ludwin Cadmiel, Ramírez Velázquez Carlos
- **Propósito:** Revisar resultados de la batería de pruebas en Postman, resolver hallazgos detectados y cerrar la documentación y sustentación.
- **Temas tratados:**
  1. Resultados de pruebas funcionales sobre los 16 endpoints: creación de los tres tipos de publicaciones, escalado de estado `PUBLICADA` → `DESTACADA` → `VIRAL`, desempate en `/api/feed/ranking`, archivo/desarchivo y eliminación.
  2. Hallazgo durante pruebas de compilación e integración: se detectaron tipos genéricos incompletos en firmas `ResponseEntity<Map<String, String>>` dentro de `GlobalExceptionHandler` y `PublicacionController.eliminar`, los cuales se señalaron para corrección inmediata antes del merge a `main`.
  3. Verificación de consistencia entre el código final, los diagramas UML y el trabajo escrito.
  4. Organización de la exposición y sustentación oral del 8 de diciembre (demostración en vivo de casos exitosos y errores 400/404).
- **Acuerdos:**
  - Aplicar las correcciones de tipado en `GlobalExceptionHandler` y `PublicacionController`, volver a ejecutar `mvn clean package` y la colección completa de Postman.
  - Fusionar `develop` en `main` tras pasar el 100% de los casos de prueba.
  - Entregar el trabajo escrito final en formatos Word (`.docx`) y Markdown (`.md`) con diagramas actualizados y reflexiones individuales firmadas.
- **Próximos pasos y responsables:**
  - Carlos: re-ejecutar pruebas de regresión tras los fixes y congelar evidencias de Postman.
  - Giovanni: validar compilación limpia en `main` y confirmar acceso al repositorio para `@migramcas`.
  - Ludwin: ensamblar y entregar el documento final el 8 de diciembre.
- **Fecha de seguimiento:** 8 de diciembre de 2026 (Entrega final y sustentación).

---

## 5. Especificación de Requerimientos

### 5.1 Requerimientos Funcionales (RF)

| ID | Requerimiento | Criterio de aceptación | Estado |
| --- | --- | --- | --- |
| **RF-01** | Consultar perfil activo | `GET /api/perfil` retorna `200 OK` con `username`, `nombre`, `biografia` y `fechaCreacion` del perfil inicial (`mi_perfil`). | Implementado |
| **RF-02** | Actualizar perfil activo | `PUT /api/perfil` actualiza `nombre` (obligatorio, máx. 80 chars) y `biografia` (máx. 200 chars) conservando inmutable `username`; rechaza nombre vacío con HTTP `400`. | Implementado |
| **RF-03** | Crear publicación de texto | `POST /api/publicaciones` con `tipo: "TEXTO"` crea `PublicacionTexto`, valida longitud de `texto` entre 10 y 280 caracteres, calcula relevancia `L + 3C + 5S` y devuelve `201 Created`. | Implementado |
| **RF-04** | Crear publicación de imagen | `POST /api/publicaciones` con `tipo: "IMAGEN"` valida `formato` (`JPG`, `PNG`, `WEBP`) y `descripcionImagen` no vacía, calcula relevancia `2L + 3C + 5S` y devuelve `201 Created`. | Implementado |
| **RF-05** | Crear publicación de video | `POST /api/publicaciones` con `tipo: "VIDEO"` valida `duracionSegundos` en `[1, 600]` y `visualizaciones >= 0`, calcula relevancia `2L + 4C + 6S + V/100` y devuelve `201 Created`. | Implementado |
| **RF-06** | Clasificar automáticamente el estado de la publicación | Toda publicación procesada por `Publicacion.publicar()` recibe `RECHAZADA` (si es inválida, relevancia `0.0`), `PUBLICADA` (`< 100`), `DESTACADA` (`100` a `< 300`) o `VIRAL` (`>= 300`). | Implementado |
| **RF-07** | Consultar detalle de publicación por ID | `GET /api/publicaciones/{id}` retorna `200 OK` con métricas, estado y lista de comentarios, o `404 Not Found` (`PUBLICACION_NO_ENCONTRADA`) si no existe. | Implementado |
| **RF-08** | Dar y quitar *me gusta* | `POST /{id}/like` incrementa `meGusta`; `DELETE /{id}/like` decrementa sin bajar de `0`. Ambos recalculan relevancia y estado en el `Feed`. | Implementado |
| **RF-09** | Agregar comentarios a una publicación | `POST /{id}/comentarios` valida texto no vacío (1–200 chars), asigna ID secuencial, usa el `username` del perfil si `autor` se omite, añade a `listaComentarios` e incrementa el contador `comentarios`. | Implementado |
| **RF-10** | Compartir publicación | `POST /{id}/compartir` incrementa `compartidos` y recalcula relevancia y estado en el `Feed`. | Implementado |
| **RF-11** | Registrar visualización polimórfica | `POST /{id}/visualizacion` incrementa `visualizaciones` y recalcula relevancia únicamente en `PublicacionVideo`; en `PublicacionTexto` e `PublicacionImagen` lanza `UnsupportedOperationException` → HTTP `400` (`OPERACION_NO_SOPORTADA`). | Implementado |
| **RF-12** | Bloquear interacciones en publicaciones rechazadas | Cualquier intento de dar like, comentar, compartir o registrar visualización en una publicación `RECHAZADA` devuelve HTTP `400` (`PUBLICACION_RECHAZADA`). | Implementado |
| **RF-13** | Archivar, consultar archivadas y desarchivar | `PATCH /{id}/archivar` marca `archivada = true` y retira del `Feed`; `GET /api/publicaciones/archivadas` lista solo las archivadas; `PATCH /{id}/desarchivar` restaura la publicación en el `Feed`. | Implementado |
| **RF-14** | Eliminar publicación | `DELETE /api/publicaciones/{id}` elimina del repositorio y del `Feed` devolviendo `200 OK`, o `404 Not Found` si no existe. | Implementado |
| **RF-15** | Consultar *Feed*, Ranking y Virales | `GET /api/feed` retorna publicaciones activas; `GET /api/feed/ranking` ordena por relevancia descendente con desempate estable; `GET /api/feed/virales` retorna solo publicaciones en estado `VIRAL`. | Implementado |
| **RF-16** | Multi-usuario, autenticación y seguimiento entre cuentas | Registro de múltiples perfiles, inicio de sesión JWT y grafo de seguidores. | Fuera de alcance |
| **RF-17** | Carga real de archivos multimedia (imágenes/videos) | Subida de binarios a almacenamiento de objetos o disco local. | Fuera de alcance |

### 5.2 Requerimientos No Funcionales (RNF)

| ID | Categoría | Descripción | Criterio de verificación | Estado |
| --- | --- | --- | --- | --- |
| **RNF-01** | Diseño POO | El paquete `com.insta.model` no debe contener anotaciones de Spring ni operadores `instanceof` / `switch` por tipo. | Inspección estática del código fuente de las 11 clases en `model`. | Implementado |
| **RNF-02** | Concurrencia | El almacenamiento en memoria y el `Feed` deben tolerar peticiones HTTP concurrentes sin corrupción de estado ni IDs duplicados. | Uso de `ConcurrentHashMap`, `AtomicLong`, `AtomicReference` y métodos `synchronized` en `Feed`. | Implementado |
| **RNF-03** | Manejo de errores | Todos los errores de negocio, validación, JSON mal formado y recursos inexistentes deben retornar JSON homogéneo `{ codigo, mensaje }`. | Pruebas en Postman contra `GlobalExceptionHandler` verificando HTTP `400` y `404`. | Implementado |
| **RNF-04** | Inversión de dependencias | Servicios y `Feed` deben depender de abstracciones (`Publicable`, `PublicacionRepository`, `PerfilRepository`) inyectadas vía `AppConfig`. | Revisión de constructores e `@Bean` en `AppConfig.java`. | Implementado |
| **RNF-05** | Portabilidad / Reproducibilidad | El proyecto debe poder compilarse y ejecutarse en cualquier equipo con JDK 25 y Maven sin instalar bases de datos externas. | Ejecución limpia de `mvn clean spring-boot:run`. | Implementado |
| **RNF-06** | Persistencia durable entre reinicios | Conservación de datos tras detener el servidor mediante RDBMS/JPA. | Base de datos externa (propuesta de mejora futura). | Fuera de alcance |

---

## 6. Diagramas UML

Todos los diagramas corresponden exactamente a la versión final del código fuente en `com.insta`. Sus fuentes Mermaid (`.mmd`) y exportaciones en alta resolución (`.png`) se encuentran en la carpeta `diagramas/`.

### 6.1 Diagrama de Clases del Dominio (`com.insta.model`)

![Diagrama de Clases del Dominio](diagramas/01_diagrama_clases_dominio.png)

```mermaid
classDiagram
    direction TB
    class Publicable {
        <<interface>>
        +publicar() ResultadoPublicacion
        +getId() Long
        +getAutor() String
    }
    class Publicacion {
        <<sealed abstract>>
        #Long id
        #String autor
        #String titulo
        #LocalDateTime fechaCreacion
        #int meGusta
        #int comentarios
        #int compartidos
        -boolean archivada
        -List~Comentario~ listaComentarios
        +publicar() ResultadoPublicacion
        #validarContenido()* boolean
        #calcularRelevancia()* double
        #getDescripcion()* String
        -validarDatosGenerales() boolean
        +darMeGusta() void
        +quitarMeGusta() void
        +agregarComentario(Comentario) void
        +compartir() void
        +registrarVisualizacion() void
        +archivar() void
        +desarchivar() void
    }
    class PublicacionTexto {
        <<final>>
        -String texto
        #validarContenido() boolean
        #calcularRelevancia() double
        #getDescripcion() String
    }
    class PublicacionImagen {
        <<final>>
        -String descripcionImagen
        -FormatoImagen formato
        #validarContenido() boolean
        #calcularRelevancia() double
        #getDescripcion() String
    }
    class PublicacionVideo {
        <<final>>
        -int duracionSegundos
        -int visualizaciones
        +registrarVisualizacion() void
        #validarContenido() boolean
        #calcularRelevancia() double
        #getDescripcion() String
    }
    class FormatoImagen {
        <<enumeration>>
        JPG
        PNG
        WEBP
    }
    class EstadoPublicacion {
        <<enumeration>>
        RECHAZADA
        PUBLICADA
        DESTACADA
        VIRAL
    }
    class Comentario {
        -Long id
        -String autor
        -String texto
        -LocalDateTime fechaCreacion
    }
    class Perfil {
        -String username
        -String nombre
        -String biografia
        -LocalDateTime fechaCreacion
        +actualizar(String, String) void
    }
    class ResultadoPublicacion {
        -Long idPublicacion
        -String autor
        -String descripcion
        -double relevancia
        -EstadoPublicacion estado
        -LocalDateTime fechaProcesamiento
    }
    class Feed {
        -List~ResultadoPublicacion~ publicaciones
        +procesar(Publicable) ResultadoPublicacion
        +procesar(List~Publicable~) List~ResultadoPublicacion~
        +eliminar(Long) void
        +obtenerTodas() List~ResultadoPublicacion~
        +obtenerVirales() List~ResultadoPublicacion~
        +generarRanking() List~ResultadoPublicacion~
    }

    Publicable <|.. Publicacion : implements
    Publicacion <|-- PublicacionTexto : permits
    Publicacion <|-- PublicacionImagen : permits
    Publicacion <|-- PublicacionVideo : permits
    Publicacion "1" *-- "0..*" Comentario : compone
    Publicacion ..> ResultadoPublicacion : crea
    PublicacionImagen --> "1" FormatoImagen : usa
    ResultadoPublicacion --> "1" EstadoPublicacion : clasifica
    Feed "1" o-- "0..*" ResultadoPublicacion : almacena
    Feed ..> Publicable : procesa (DIP)
```

**Explicación del Diagrama de Clases:**
- **Contrato e Inversión de Dependencias (`Publicable` y `Feed`):** `Feed` depende únicamente de la interfaz `Publicable` (`publicar()`, `getId()`, `getAutor()`), no de subclases concretas. Cada vez que procesa un objeto `Publicable`, actualiza o inserta el `ResultadoPublicacion` correspondiente.
- **Jerarquía sellada (`sealed` / `final`):** `Publicacion` declara `permits PublicacionTexto, PublicacionImagen, PublicacionVideo`, restringiendo en tiempo de compilación qué formatos existen en el dominio. Sus tres subclases son `final`.
- **Composición y Agregación:** `Publicacion` **compone** (`*--`) su lista privada de objetos `Comentario` (expuesta de forma segura mediante `Collections.unmodifiableList`). Por su parte, `Feed` **agrega** (`o--`) objetos inmutables `ResultadoPublicacion`, cada uno clasificado por el enumerado `EstadoPublicacion`.
- **Especialización de atributos:** `PublicacionImagen` se asocia con el enumerado `FormatoImagen`, `PublicacionTexto` encapsula `texto` y `PublicacionVideo` añade `duracionSegundos`, `visualizaciones` y sobrescribe `registrarVisualizacion()`.

### 6.2 Diagrama de Arquitectura por Capas y Dependencias

![Arquitectura por Capas](diagramas/02_arquitectura_capas.png)

**Explicación:** La arquitectura organiza las 32 clases Java en 7 paquetes especializados más la clase de arranque `InstaApplication`. El flujo de control desciende de `controller` → `service` → `repository`/`model`, mientras que `dto` aísla los contratos HTTP de las entidades internas, `exception` intercepta fallos transversalmente mediante `@RestControllerAdvice` y `config` (`AppConfig`) inyecta explícitamente las implementaciones concretas hacia las interfaces.

### 6.3 Diagrama de Secuencia 1 — Creación de Publicación y Evaluación (Factory + Template Method)

![Diagrama de Secuencia - Crear Publicación](diagramas/03_secuencia_crear_publicacion.png)

```mermaid
sequenceDiagram
    actor Cliente as Cliente (Postman)
    participant Ctrl as PublicacionController
    participant Svc as FeedService
    participant Repo as Repositorios
    participant Fac as PublicacionFactory
    participant Feed as Feed
    participant Pub as Publicacion (Template)

    Cliente->>Ctrl: POST /api/publicaciones (JSON)
    Ctrl->>Svc: crearPublicacion(request)
    Svc->>Repo: generarId() & obtenerPerfil().getUsername()
    Repo-->>Svc: id, autor
    Svc->>Fac: crear(id, autor, request)
    Fac-->>Svc: instancia (Texto | Imagen | Video)
    Svc->>Repo: guardar(publicacion)
    Svc->>Feed: procesar(publicacion)
    Feed->>Pub: publicar()
    Pub->>Pub: validarDatosGenerales() && validarContenido()
    Pub->>Pub: calcularRelevancia() y clasificar EstadoPublicacion
    Pub-->>Feed: ResultadoPublicacion
    Feed-->>Svc: ResultadoPublicacion
    Svc-->>Ctrl: PublicacionResponse
    Ctrl-->>Cliente: 201 Created (JSON)
```

**Explicación:** Cuando el cliente envía un `POST /api/publicaciones`, Spring valida primero el DTO `CrearPublicacionRequest` con `@Valid`. `FeedService` solicita un nuevo ID atómico al repositorio y el `username` al perfil activo, delega la instanciación a `PublicacionFactory`, guarda la entidad en memoria y llama a `feed.procesar(publicacion)`. Dentro de `Feed`, se invoca el método plantilla `publicar()` (marcado `final` en `Publicacion`), que ejecuta las validaciones y el cálculo polimórfico de relevancia, genera un `ResultadoPublicacion` y lo indexa en el *feed* antes de devolver HTTP `201 Created`.

### 6.4 Diagrama de Secuencia 2 — Interacción Polimórfica y Manejo de Excepciones

![Diagrama de Secuencia - Visualización Polimórfica](diagramas/04_secuencia_visualizacion_polimorfica.png)

```mermaid
sequenceDiagram
    actor Cliente as Cliente (Postman)
    participant Ctrl as PublicacionController
    participant Svc as FeedService
    participant Pub as Publicacion (Runtime)
    participant Feed as Feed
    participant Exc as GlobalExceptionHandler

    Cliente->>Ctrl: POST /api/publicaciones/{id}/visualizacion
    Ctrl->>Svc: registrarVisualizacion(id)
    Svc->>Svc: buscarActivaParaInteraccion(id)
    alt Instancia es PublicacionVideo
        Svc->>Pub: registrarVisualizacion() [visualizaciones++]
        Svc->>Feed: procesar(publicacion)
        Feed-->>Svc: ResultadoPublicacion actualizado
        Ctrl-->>Cliente: 200 OK (PublicacionResponse)
    else Instancia es PublicacionTexto o PublicacionImagen
        Svc->>Pub: registrarVisualizacion()
        Pub-->>Exc: UnsupportedOperationException
        Exc-->>Cliente: 400 Bad Request (OPERACION_NO_SOPORTADA)
    end
```

**Explicación:** Este flujo evidencia el **polimorfismo puro sin `instanceof`**. `FeedService.registrarVisualizacion(id)` primero valida que la publicación exista y no esté en estado `RECHAZADA`, y luego invoca directamente `publicacion.registrarVisualizacion()`. En tiempo de ejecución, la JVM despacha el método según la instancia real: si es `PublicacionVideo`, incrementa `visualizaciones` y actualiza su relevancia en `Feed`; si es `PublicacionTexto` o `PublicacionImagen`, se ejecuta el método heredado de `Publicacion`, el cual lanza `UnsupportedOperationException`. `GlobalExceptionHandler` captura dicha excepción automáticamente y devuelve un HTTP `400 Bad Request` con código `OPERACION_NO_SOPORTADA`.

---

## 7. Documento Técnico Final

### 7.1 Arquitectura, dependencias y componentes

La aplicación sigue una arquitectura en capas inspirada en principios de diseño limpio (*Clean / Hexagonal-lite*), distribuyendo **32 archivos `.java`** en la raíz y siete paquetes bajo `src/main/java/com/insta/`:

| Paquete | Archivos | Responsabilidad arquitectónica | Dependencias hacia |
| --- | --- | --- | --- |
| `com.insta` | `InstaApplication` (1) | Punto de entrada `@SpringBootApplication`. | Spring Boot |
| `com.insta.model` | `Publicable`, `Publicacion`, `PublicacionTexto`, `PublicacionImagen`, `PublicacionVideo`, `FormatoImagen`, `EstadoPublicacion`, `Perfil`, `Comentario`, `ResultadoPublicacion`, `Feed` (11) | **Núcleo de dominio puro.** Entidades, enumerados, objetos inmutables, invariantes y reglas de negocio. Sin dependencias de Spring ni de capas externas. | Solo JDK estándar (`java.time`, `java.util`) |
| `com.insta.repository` | `PublicacionRepository`, `InMemoryPublicacionRepository`, `PerfilRepository`, `InMemoryPerfilRepository` (4) | Abstracciones e implementaciones en memoria seguras para concurrencia. | `model`, `java.util.concurrent` |
| `com.insta.config` | `AppConfig` (1) | Configuración explícita de beans (`@Configuration`, `@Bean`) para inyectar implementaciones concretas a interfaces y exponer `Feed`. | `model`, `repository`, Spring Context |
| `com.insta.exception` | `BusinessException`, `ResourceNotFoundException`, `GlobalExceptionHandler` (3) | Excepciones semánticas de negocio y manejador global `@RestControllerAdvice` que traduce errores a HTTP `400` y `404`. | Spring Web |
| `com.insta.dto` | `CrearPublicacionRequest`, `ActualizarPerfilRequest`, `ComentarioRequest`, `ComentarioResponse`, `PerfilResponse`, `PublicacionResponse` (6) | Contratos JSON de entrada (con anotaciones Jakarta Validation) y de salida (Java `record` con métodos fábrica estáticos `from(...)`). | `model`, `jakarta.validation` |
| `com.insta.service` | `PublicacionFactory`, `PerfilService`, `FeedService` (3) | Orquestación de casos de uso, fábrica de subclases desde JSON y coordinación entre repositorios y `Feed`. | `model`, `repository`, `dto`, `exception`, Spring |
| `com.insta.controller` | `PerfilController`, `PublicacionController`, `FeedController` (3) | Capa de exposición REST (`/api/perfil`, `/api/publicaciones`, `/api/feed`) y validación `@Valid`. | `service`, `dto`, `model` (`ResultadoPublicacion`), Spring Web |

### 7.2 Modelo de dominio, entidades y reglas de negocio

El dominio se diseñó deliberadamente como un **Rich Domain Model**: las clases protegen sus propios invariantes desde el constructor y exponen operaciones semánticas del negocio (`darMeGusta()`, `quitarMeGusta()`, `agregarComentario()`, `archivar()`, `actualizar()`, `publicar()`) en lugar de *setters* públicos indiscriminados.

#### Reglas de negocio por entidad y subclase

| Componente | Validaciones e invariantes | Regla de negocio / Fórmula |
| --- | --- | --- |
| **`Perfil`** | `username` y `nombre` no pueden ser nulos ni en blanco; `username` y `fechaCreacion` son `final`. | `actualizar(nombre, biografia)` normaliza con `trim()`, convierte `biografia == null` a `""` y lanza `IllegalArgumentException` si el nombre queda vacío. |
| **`Comentario`** | `autor` no nulo/en blanco; `texto` obligatorio entre `1` y `200` caracteres. | Entidad inmutable; al agregarse a `Publicacion` incrementa atómicamente el contador `comentarios` y se almacena en `listaComentarios`. |
| **`Publicacion`** (base) | `id != null`, `autor` y `titulo` no nulos/en blanco, `meGusta >= 0`, `comentarios >= 0`, `compartidos >= 0`. | `quitarMeGusta()` protege el límite inferior (`>= 0`). `registrarVisualizacion()` lanza `UnsupportedOperationException` por defecto. `archivar()` / `desarchivar()` controlan visibilidad en el `Feed`. |
| **`PublicacionTexto`** | `texto != null` y longitud entre **10 y 280 caracteres**. | $\text{Relevancia} = L + 3C + 5S$<br>Descripción: `"Texto \| {titulo} \| {autor}"` |
| **`PublicacionImagen`** | `descripcionImagen` no nula/en blanco y `formato != null` (`JPG`, `PNG`, `WEBP`). | $\text{Relevancia} = 2L + 3C + 5S$<br>Descripción: `"Imagen \| {titulo} \| {formato} \| {autor}"` |
| **`PublicacionVideo`** | `1 <= duracionSegundos <= 600` y `visualizaciones >= 0`. | $\text{Relevancia} = 2L + 4C + 6S + \frac{V}{100}$<br>Descripción: `"Video \| {titulo} \| {duracion}s \| {autor}"`<br>Sobrescribe `registrarVisualizacion()` sumando `1` a `visualizaciones`. |
| **Clasificación (`EstadoPublicacion`)** | Evaluada exclusivamente dentro del método `final publicar()`. | • Inválida → `RECHAZADA` (`relevancia = 0.0`)<br>• Válida y `relevancia < 100` → `PUBLICADA`<br>• Válida y `100 <= relevancia < 300` → `DESTACADA`<br>• Válida y `relevancia >= 300` → `VIRAL` |
| **`Feed`** | Colección sincronizada de `ResultadoPublicacion`. | `procesar()` reemplaza el resultado previo si ya existe `idPublicacion` (evitando duplicados). `generarRanking()` ordena de mayor a menor relevancia y desempata manteniendo el orden original de inserción. |
| **`FeedService`** (reglas de aplicación) | Bloqueo de interacciones sobre publicaciones rechazadas y respeto de estado archivado. | Si `publicacion.publicar().getEstado() == RECHAZADA`, lanza `BusinessException("PUBLICACION_RECHAZADA")`. Al archivar retira del `Feed`; al desarchivar reevalúa y reincorpora al `Feed`. |

*(Donde $L = \text{meGusta}$, $C = \text{comentarios}$, $S = \text{compartidos}$, $V = \text{visualizaciones}$).*

### 7.3 Uso justificado de mecanismos de POO y patrones de diseño

Cada mecanismo aplicado responde a un problema concreto del dominio y evita la sobreingeniería:

1. **Clases selladas (`sealed` / `final` — Java moderno):** `public sealed abstract class Publicacion permits PublicacionTexto, PublicacionImagen, PublicacionVideo` garantiza en tiempo de compilación que ninguna clase externa pueda romper la jerarquía ni introducir tipos sin reglas de relevancia definidas.
2. **Patrón *Template Method*:** En `Publicacion`, el método `public final ResultadoPublicacion publicar()` fija el esqueleto invariable del algoritmo (validación general + validación específica → cálculo de relevancia → clasificación de estado → construcción de `ResultadoPublicacion`). Al ser `final`, ninguna subclase puede eludir las validaciones ni alterar los umbrales de viralidad, delegando únicamente los ganchos abstractos `validarContenido()`, `calcularRelevancia()` y `getDescripcion()`.
3. **Polimorfismo puro (eliminación de `instanceof` y `switch` por tipo):** El registro de visualizaciones no pregunta `if (pub instanceof PublicacionVideo)`. En su lugar, la clase base define el comportamiento seguro por defecto (`throw new UnsupportedOperationException(...)`) y solo `PublicacionVideo` lo sobrescribe. Así, `FeedService` permanece completamente agnóstico al subtipo concreto.
4. **Patrón *Factory* (`PublicacionFactory`):** Al recibir un JSON plano (`CrearPublicacionRequest`) por HTTP, en algún punto fronterizo debe decidirse qué subclase instanciar. Aislar ese único `switch` dentro de `PublicacionFactory` (en la capa `service`) mantiene limpio el dominio y centraliza la traducción de `tipo` y `FormatoImagen`.
5. **Principio de Inversión de Dependencias (DIP):**
   - `Feed` opera sobre la interfaz `Publicable`, permitiendo procesar cualquier futuro contenido publicable sin modificar el motor de ranking.
   - `FeedService` y `PerfilService` dependen de `PublicacionRepository` y `PerfilRepository`, no de sus implementaciones en memoria, las cuales se enlazan centralmente en `AppConfig`.
6. **Encapsulamiento e Inmutabilidad:** Los identificadores y fechas son `final`; las colecciones retornadas (`getListaComentarios()`, `Feed.obtenerTodas()`) se envuelven en `Collections.unmodifiableList(...)` para impedir mutaciones externas; los DTOs de respuesta emplean Java `record`, reduciendo código repetitivo y garantizando inmutabilidad en la serialización JSON.

### 7.4 Persistencia, contrato API REST y manejo de excepciones

#### Justificación de la persistencia en memoria *thread-safe*
Con base en el alcance académico del proyecto, se optó por persistencia en memoria desacoplada detrás de las interfaces `PublicacionRepository` y `PerfilRepository`. Esta elección elimina dependencias externas de infraestructura (motores SQL/Docker) para garantizar una ejecución inmediata y reproducible en cualquier equipo, a la vez que demuestra preparación para entornos concurrentes de Spring Boot (donde Tomcat despacha peticiones en múltiples hilos):
- `InMemoryPublicacionRepository` utiliza `ConcurrentHashMap<Long, Publicacion>` y secuencias `AtomicLong` independientes para publicaciones y comentarios.
- `InMemoryPerfilRepository` utiliza `AtomicReference<Perfil>` inicializado con el perfil base `"mi_perfil"`.
- `Feed` protege todas sus lecturas y escrituras mediante métodos `synchronized` y devuelve copias defensivas inmutables.
- Gracias al desacoplamiento por interfaces, migrar a JPA/PostgreSQL en el futuro solo requeriría reemplazar los `@Bean` en `AppConfig` sin tocar `model`, `service` ni `controller`.

#### Contrato completo de la API REST (16 endpoints)

| # | Método | Ruta | Descripción | Respuesta exitosa | Errores posibles |
| --- | --- | --- | --- | --- | --- |
| 1 | `GET` | `/api/perfil` | Obtiene el perfil activo único. | `200 OK` (`PerfilResponse`) | — |
| 2 | `PUT` | `/api/perfil` | Actualiza `nombre` y `biografia` del perfil. | `200 OK` (`PerfilResponse`) | `400` (`SOLICITUD_INVALIDA`, `DATO_INVALIDO`) |
| 3 | `POST` | `/api/publicaciones` | Crea publicación (`TEXTO`, `IMAGEN` o `VIDEO`) y la procesa en el `Feed`. | `201 Created` (`PublicacionResponse`) | `400` (`SOLICITUD_INVALIDA`, `TIPO_INVALIDO`, `FORMATO_INVALIDO`, `JSON_INVALIDO`) |
| 4 | `GET` | `/api/publicaciones/{id}` | Consulta el detalle completo y comentarios de una publicación. | `200 OK` (`PublicacionResponse`) | `404` (`PUBLICACION_NO_ENCONTRADA`) |
| 5 | `GET` | `/api/publicaciones/archivadas` | Lista todas las publicaciones marcadas como archivadas. | `200 OK` (`List<PublicacionResponse>`) | — |
| 6 | `POST` | `/api/publicaciones/{id}/like` | Suma 1 *me gusta* y recalcula relevancia. | `200 OK` (`PublicacionResponse`) | `404`, `400` (`PUBLICACION_RECHAZADA`) |
| 7 | `DELETE` | `/api/publicaciones/{id}/like` | Resta 1 *me gusta* (mínimo 0) y recalcula relevancia. | `200 OK` (`PublicacionResponse`) | `404`, `400` (`PUBLICACION_RECHAZADA`) |
| 8 | `POST` | `/api/publicaciones/{id}/comentarios` | Agrega comentario y recalcula relevancia. | `200 OK` (`PublicacionResponse`) | `404`, `400` (`SOLICITUD_INVALIDA`, `PUBLICACION_RECHAZADA`) |
| 9 | `POST` | `/api/publicaciones/{id}/compartir` | Incrementa compartidos y recalcula relevancia. | `200 OK` (`PublicacionResponse`) | `404`, `400` (`PUBLICACION_RECHAZADA`) |
| 10 | `POST` | `/api/publicaciones/{id}/visualizacion` | Suma 1 visualización (solo `PublicacionVideo`). | `200 OK` (`PublicacionResponse`) | `404`, `400` (`OPERACION_NO_SOPORTADA`, `PUBLICACION_RECHAZADA`) |
| 11 | `PATCH` | `/api/publicaciones/{id}/archivar` | Archiva la publicación y la retira del `Feed`. | `200 OK` (`PublicacionResponse`) | `404` (`PUBLICACION_NO_ENCONTRADA`) |
| 12 | `PATCH` | `/api/publicaciones/{id}/desarchivar` | Desarchiva y vuelve a procesar en el `Feed`. | `200 OK` (`PublicacionResponse`) | `404` (`PUBLICACION_NO_ENCONTRADA`) |
| 13 | `DELETE` | `/api/publicaciones/{id}` | Elimina permanentemente la publicación del repositorio y del `Feed`. | `200 OK` (`{ "mensaje": "..." }`) | `404` (`PUBLICACION_NO_ENCONTRADA`) |
| 14 | `GET` | `/api/feed` | Obtiene todas las publicaciones activas en el `Feed`. | `200 OK` (`List<ResultadoPublicacion>`) | — |
| 15 | `GET` | `/api/feed/ranking` | Obtiene publicaciones ordenadas por relevancia descendente. | `200 OK` (`List<ResultadoPublicacion>`) | — |
| 16 | `GET` | `/api/feed/virales` | Obtiene únicamente las publicaciones en estado `VIRAL`. | `200 OK` (`List<ResultadoPublicacion>`) | — |

#### Manejo centralizado de excepciones (`GlobalExceptionHandler`)

Todas las respuestas de error comparten una estructura JSON predecible `{ "codigo": "...", "mensaje": "..." }`:

| Excepción capturada | Código HTTP | Campo `codigo` | Escenario típico |
| --- | --- | --- | --- |
| `BusinessException` | `400 Bad Request` | `TIPO_INVALIDO`, `FORMATO_INVALIDO`, `PUBLICACION_RECHAZADA` | Tipo/formato desconocido o interacción sobre publicación rechazada. |
| `ResourceNotFoundException` | `404 Not Found` | `PUBLICACION_NO_ENCONTRADA` | Consulta, interacción o borrado de un ID inexistente. |
| `MethodArgumentNotValidException` | `400 Bad Request` | `SOLICITUD_INVALIDA` | Campos obligatorios omitidos o valores negativos detectados por `@Valid`. |
| `UnsupportedOperationException` | `400 Bad Request` | `OPERACION_NO_SOPORTADA` | Llamada a `/visualizacion` en `PublicacionTexto` o `PublicacionImagen`. |
| `IllegalArgumentException` | `400 Bad Request` | `DATO_INVALIDO` | Violación de invariante directa en entidades de dominio (`Perfil`, `Comentario`). |
| `HttpMessageNotReadableException` | `400 Bad Request` | `JSON_INVALIDO` | Cuerpo JSON mal formado o tipos incompatibles (p. ej. texto en campo entero). |

### 7.5 Instrucciones reproducibles de compilación, ejecución y verificación

#### Prerrequisitos
- **Java Development Kit (JDK) 25** (verificado con OpenJDK `25.0.2`).
- **Apache Maven 3.9+** o el wrapper incluido en el repositorio (`.\mvnw.cmd` en Windows / `./mvnw` en Linux y macOS).
- **Postman** (para importar `docs/insta-api.postman_collection.json`) o **cURL**.

#### Compilación, pruebas y ejecución
```bash
# 1. Clonar el repositorio y entrar al directorio raíz
git clone https://github.com/giovannidejesus479-rgb/Proyecto-final-insta.git
cd Proyecto-final-insta

# 2. Compilar y ejecutar verificación de arranque Spring Boot (verificado: BUILD SUCCESS)
.\mvnw.cmd clean test     # o: mvn clean test

# 3. Iniciar la API REST (puerto por defecto: 8080)
.\mvnw.cmd spring-boot:run
```

> **Resultado verificado en entorno local (`develop` commit `1f06423`):** `mvn clean test` compila las 32 clases Java (`release 25`, Spring Boot `4.2.0`) y ejecuta `com.insta.InstaApplicationTests.contextLoads()` con resultado `Tests run: 1, Failures: 0, Errors: 0` → **`BUILD SUCCESS`**.

#### Colección reproducible de Postman (`docs/insta-api.postman_collection.json` — 23 peticiones)

El repositorio incluye la colección exportada en `docs/insta-api.postman_collection.json` (con la variable `{{baseUrl}} = http://localhost:8080`), estructurada en **4 carpetas y 23 peticiones ejecutables en orden**:

| Carpeta en Postman | Cantidad | Escenarios cubiertos en la colección |
| --- | --- | --- |
| **1. Perfil** | 2 | `Obtener perfil activo (200)`, `Actualizar perfil (200)`. |
| **2. Publicaciones - Casos Exitosos** | 12 | `Crear IMAGEN viral - ID 1 (201)`, `Crear VIDEO reel - ID 2 (201)`, `Crear TEXTO valido - ID 3 (201)`, `Crear TEXTO rechazado por regla de dominio - ID 4 (201 RECHAZADA)`, `Dar Me Gusta a ID 2 (200)`, `Agregar comentario a ID 2 (200)`, `Registrar visualizacion en VIDEO ID 2 (200)`, `Compartir ID 2 (200)`, `Archivar ID 3 (200)`, `Listar archivadas (200)`, `Desarchivar ID 3 (200)`, `Consultar detalle ID 2 (200)`. |
| **3. Feed** | 3 | `Obtener todo el Feed (200)`, `Obtener Ranking descendente (200)`, `Obtener solo Virales (200)`. |
| **4. Casos de Error (400 / 404)** | 6 | `Error - Falta titulo obligatorio (400 SOLICITUD_INVALIDA)`, `Error - Tipo inexistente (400 TIPO_INVALIDO)`, `Error - Visualizacion en IMAGEN ID 1 (400 OPERACION_NO_SOPORTADA)`, `Error - Like en publicacion RECHAZADA ID 4 (400 PUBLICACION_RECHAZADA)`, `Error - Publicacion inexistente ID 999 (404 PUBLICACION_NO_ENCONTRADA)`, `Eliminar ID 3 (200) y reintentar para validar 404`. |

#### Matriz resumen de escenarios clave verificados

| Caso | Escenario de prueba | Petición HTTP y cuerpo JSON | Resultado esperado |
| --- | --- | --- | --- |
| **CP-01** | Actualizar perfil | `PUT /api/perfil`<br>`{"nombre": "Equipo 1 MPOO", "biografia": "Proyecto Final UNAM FI"}` | `200 OK`; `username` sigue siendo `"mi_perfil"`, nombre y biografía actualizados. |
| **CP-02** | Crear Texto válido (`PUBLICADA`) | `POST /api/publicaciones`<br>`{"tipo":"TEXTO","titulo":"Primer post","texto":"Aprendiendo POO con modelo rico en Java 25","meGusta":10,"comentarios":2,"compartidos":1}` | `201 Created`; `relevancia = 10 + 6 + 5 = 21.0`, `estado = "PUBLICADA"`. |
| **CP-03** | Crear Imagen destacada (`DESTACADA`) | `POST /api/publicaciones`<br>`{"tipo":"IMAGEN","titulo":"Atardecer CU","descripcionImagen":"Vista desde la Facultad de Ingeniería","formato":"PNG","meGusta":50,"comentarios":10,"compartidos":5}` | `201 Created`; `relevancia = 100 + 30 + 25 = 155.0`, `estado = "DESTACADA"`. |
| **CP-04** | Crear Video viral (`VIRAL`) | `POST /api/publicaciones`<br>`{"tipo":"VIDEO","titulo":"Demo Spring Boot","duracionSegundos":120,"visualizaciones":5000,"meGusta":100,"comentarios":20,"compartidos":10}` | `201 Created`; `relevancia = 200 + 80 + 60 + 50 = 390.0`, `estado = "VIRAL"`. |
| **CP-05** | Crear Texto inválido (`RECHAZADA`) | `POST /api/publicaciones`<br>`{"tipo":"TEXTO","titulo":"Corto","texto":"Hola"}` | `201 Created`; `relevancia = 0.0`, `estado = "RECHAZADA"` (texto < 10 chars). |
| **CP-06** | Bloqueo de interacción en `RECHAZADA` | `POST /api/publicaciones/4/like` | `400 Bad Request`; `{"codigo":"PUBLICACION_RECHAZADA", ...}`. |
| **CP-07** | Visualización en Video (éxito polimórfico) | `POST /api/publicaciones/3/visualizacion` | `200 OK`; `visualizaciones` aumenta en 1 y `relevancia` sube `+0.01` (`390.01`). |
| **CP-08** | Visualización en Texto/Imagen (polimorfismo sin `instanceof`) | `POST /api/publicaciones/2/visualizacion` | `400 Bad Request`; `{"codigo":"OPERACION_NO_SOPORTADA","mensaje":"Solo las publicaciones de video permiten registrar visualizaciones"}`. |
| **CP-09** | Comentar con autor implícito | `POST /api/publicaciones/1/comentarios`<br>`{"texto":"Excelente diseño orientado a objetos"}` | `200 OK`; comentario agregado con `autor = "mi_perfil"`, `comentarios` aumenta en 1 y `relevancia` sube `+3.0`. |
| **CP-10** | Ranking y filtro de virales | `GET /api/feed/ranking` y `GET /api/feed/virales` | `/ranking` ordena `[ID 3 (390.01), ID 2 (155.0), ID 1 (24.0), ID 4 (0.0)]`; `/virales` retorna solo `ID 3`. |
| **CP-11** | Archivar y desarchivar | `PATCH /api/publicaciones/2/archivar` → `GET /api/feed` → `PATCH /api/publicaciones/2/desarchivar` | Al archivar desaparece de `/api/feed` y aparece en `/api/publicaciones/archivadas`; al desarchivar reaparece en `/api/feed`. |
| **CP-12** | Recurso inexistente y validación `@Valid` | `GET /api/publicaciones/999` y `POST /api/publicaciones` con `{}` | `404 Not Found` (`PUBLICACION_NO_ENCONTRADA`) y `400 Bad Request` (`SOLICITUD_INVALIDA`). |

### 7.6 Aportaciones técnicas, decisiones de diseño y revisiones por integrante

- **Giovanni Gabriel de Jesús Carranza (`@giovannidejesus479-rgb`, Líder Técnico — Base + Módulo 1):**
  - Configuró la estructura base Maven/Spring Boot 4.2.0 (`pom.xml`, `InstaApplication.java`, `application.properties`, `.gitignore`, `mvnw`) en el commit `9ae4007` y las ramas `main` y `develop`.
  - Diseñó e implementó las 11 clases del paquete `com.insta.model` (**PR #2**, commit `65d989e`), tomando las decisiones clave de usar clases selladas (`sealed`/`final`), *Template Method* en `Publicacion.publicar()`, comportamiento polimórfico por defecto en `registrarVisualizacion()`, listas inmutables para comentarios y sincronización en `Feed` con desempate estable en `generarRanking()`.
  - Revisó y fusionó **PR #1** (`159b055`), corrigió el tipado genérico en `PublicacionController.eliminar` (`a5ed381`) y restauró `com.insta.model` tras la integración de ramas (`1f06423`), garantizando compilación y pruebas en verde.

- **Salinas Luciano Ludwin Cadmiel (`@ludwincadmielsalinasluciano`, Analista de Requerimientos y Responsable de Documentación — Módulo 2):**
  - Levantó y formalizó los requerimientos funcionales (`RF-01` a `RF-17`), no funcionales (`RNF-01` a `RNF-06`), criterios de aceptación y exclusiones.
  - Implementó los 14 archivos de infraestructura y contratos en **PR #1** mediante **5 commits atómicos** (`8533741` `repository`, `f4e23bc` `config`, `81bb781` `exception`, `4dcadf6` DTOs de entrada y `1088f8d` records de respuesta), incorporando persistencia *thread-safe*, `AppConfig` y `GlobalExceptionHandler` con `ResponseEntity<Map<String, String>>`.
  - Revisó y fusionó **PR #2** (`d005f5f`) y elaboró los diagramas UML de clases, arquitectura y secuencia, las cinco minutas de seguimiento y el documento técnico final en Word y Markdown.

- **Ramírez Velázquez Carlos (`@ElCharlzzz`, Responsable de Pruebas — Módulo 3):**
  - Implementó los 6 archivos de lógica de aplicación y exposición REST (`PublicacionFactory`, `PerfilService`, `FeedService`, `PerfilController`, `PublicacionController`, `FeedController`), el `README.md` definitivo y la colección reproducible `docs/insta-api.postman_collection.json` mediante **PR #3** (`452b873`) y **PR #4** (`775d92f`).
  - Implementó las reglas de orquestación críticas en `FeedService`: prevención de interacciones en publicaciones `RECHAZADA`, asignación automática de autor en comentarios y manejo coherente del estado `archivada` frente al `Feed`.
  - Diseñó la batería de **23 peticiones reproducibles en Postman** distribuidas en 4 carpetas (Perfil, Casos Exitosos, Feed y Casos de Error 400/404) y validó las correcciones de compilación e integración.

### 7.7 Limitaciones, pendientes y posibles mejoras

#### Limitaciones actuales
1. **Volatilidad de datos:** Al utilizar almacenamiento en memoria, el estado se reinicia cada vez que se detiene la aplicación (conservando únicamente el perfil por defecto `"mi_perfil"`).
2. **Cuenta única:** No existe separación multi-tenant ni control de autenticación/autorización por usuario.
3. **Pruebas automatizadas:** El proyecto cuenta con prueba de arranque de contexto en Spring Boot (`InstaApplicationTests.contextLoads()`, pasando en verde) y una colección reproducible de 23 pruebas en Postman (`docs/insta-api.postman_collection.json`); ampliar la cobertura con pruebas unitarias JUnit 5 + `MockMvc` queda como mejora futura.
4. **Estado de cierre en producción:** La versión integrada y probada fue fusionada en `main` mediante el **PR #5 (`develop` → `main`, commit `5885309`)**, validada con `.\mvnw.cmd clean test` (`BUILD SUCCESS`) y las **23/23 peticiones** de `docs/insta-api.postman_collection.json` ejecutadas en vivo contra `http://localhost:8080`.

#### Posibles mejoras futuras
- Incorporar **Spring Data JPA** con PostgreSQL/H2 implementando `PublicacionRepository` y `PerfilRepository` sin modificar el dominio ni los servicios.
- Agregar documentación interactiva **OpenAPI / Swagger UI** (`springdoc-openapi`) y una suite de pruebas automatizadas con **JUnit 5 + MockMvc**.
- Extender el dominio hacia múltiples perfiles, relaciones de seguimiento y paginación en `GET /api/feed` y `/api/feed/ranking`.

---

## 8. Reflexiones Individuales

### Giovanni Gabriel de Jesús Carranza — Líder Técnico

- **¿Cuáles fueron mis aportaciones técnicas?**  
  Estuve a cargo del arranque técnico del proyecto (configuración de Maven, Spring Boot, `InstaApplication.java` y estrategia de ramas `main`/`develop`) y del diseño e implementación completa del paquete `com.insta.model` (11 archivos). Estructuré la jerarquía sellada de `Publicacion`, el patrón *Template Method* en `publicar()`, el mecanismo polimórfico para `registrarVisualizacion()` sin `instanceof` y la lógica sincronizada de `Feed` con ranking y filtro de virales.
- **¿Qué dificultades resolví?**  
  El mayor reto técnico fue diseñar un dominio realmente rico que no dependiera de Spring y, al mismo tiempo, ofreciera una interfaz limpia para que los módulos de Ludwin y Carlos se acoplaran sin romper el encapsulamiento. También cuidé que `Feed.generarRanking()` no alterara la lista interna ni produjera empates inconsistentes, y que las publicaciones rechazadas o archivadas mantuvieran coherencia de estado.
- **¿Cómo participé en decisiones e integración?**  
  Coordiné las decisiones arquitectónicas en las reuniones semanales, definí los contratos base entre `model`, `repository` y `service`, y revisé los Pull Requests de mis compañeros para garantizar coherencia de nombres, ausencia de ramificaciones por tipo en el dominio y compilación limpia antes de integrar a `develop` y `main`.
- **¿Qué aprendí de otros integrantes?**  
  De Ludwin aprendí la importancia de aislar los contratos HTTP con Java `record` y validaciones declarativas en DTOs, así como a traducir decisiones de código a documentación clara y trazable. De Carlos aprendí a pensar en casos borde desde la perspectiva del consumidor de la API —por ejemplo, qué sucede cuando se intenta interactuar con una publicación rechazada o con un JSON mal formado—.
- **¿Qué mejoraría al colaborar nuevamente?**  
  Establecería desde la primera semana pruebas unitarias automatizadas en GitHub Actions para detectar de inmediato errores de compilación o regresión en cada Pull Request antes de la revisión manual.

---

### Salinas Luciano Ludwin Cadmiel — Analista de Requerimientos y Responsable de Documentación

- **¿Cuáles fueron mis aportaciones técnicas?**  
  Definí el alcance, la matriz de requerimientos (`RF` y `RNF`) y los criterios de aceptación del sistema. En el plano de programación desarrollé el Módulo 2 (14 archivos Java): las interfaces e implementaciones *thread-safe* en `com.insta.repository`, la configuración explícita de inyección de dependencias en `AppConfig`, las excepciones personalizadas y `GlobalExceptionHandler`, así como los 6 DTOs de entrada y salida. Además coordiné los diagramas UML, las minutas y el documento técnico final.
- **¿Qué dificultades resolví?**  
  El reto principal fue asegurar que la persistencia en memoria fuera segura ante concurrencia (`ConcurrentHashMap`, `AtomicLong`, `AtomicReference`) sin filtrar detalles de implementación hacia los servicios, y mapear de forma uniforme tanto las excepciones propias (`BusinessException`, `ResourceNotFoundException`) como las excepciones nativas de Java y Spring (`UnsupportedOperationException`, `MethodArgumentNotValidException`, `HttpMessageNotReadableException`). También fue retador mantener los diagramas UML y el documento sincronizados con cada ajuste de código.
- **¿Cómo participé en decisiones e integración?**  
  Participé activamente definiendo cómo los DTOs se comunicarían con el modelo de Giovanni y cómo `GlobalExceptionHandler` respondería ante los errores provocados en la capa de servicios de Carlos. Integré mi trabajo mediante la rama `feature/modulo-infraestructura-contratos` y validé que el código final coincidiera punto por punto con los diagramas y requerimientos documentados.
- **¿Qué aprendí de otros integrantes?**  
  De Giovanni comprendí a profundidad cómo las clases `sealed` y el patrón *Template Method* eliminan condicionales repetitivos y protegen las reglas del negocio desde el compilador. De Carlos aprendí cómo estructurar el patrón *Factory* en la capa de servicios y cómo diseñar pruebas sistemáticas en Postman que evidencian tanto el camino feliz como los errores esperados.
- **¿Qué mejoraría al colaborar nuevamente?**  
  Versionaría los diagramas y el contrato de endpoints (OpenAPI/Postman) desde el inicio junto con los DTOs para acelerar todavía más la integración entre la capa de infraestructura y la de controladores.

---

### Ramírez Velázquez Carlos — Responsable de Pruebas

- **¿Cuáles fueron mis aportaciones técnicas?**  
  Implementé el Módulo 3 completo (6 archivos Java): `PublicacionFactory`, `PerfilService`, `FeedService`, `PerfilController`, `PublicacionController` y `FeedController`, además de redactar el `README.md` y diseñar la batería de 12 escenarios de prueba en Postman. Me encargué de validar todos los endpoints, las transiciones de estado de relevancia, el archivado/desarchivado y los códigos HTTP de error `400` y `404`.
- **¿Qué dificultades resolví?**  
  El mayor desafío fue orquestar los casos de uso en `FeedService` sin invadir la lógica del dominio ni introducir `instanceof`: por ejemplo, respetar el comportamiento polimórfico al registrar visualizaciones, impedir interacciones sobre publicaciones `RECHAZADA` y evitar que una publicación archivada reapareciera accidentalmente en el `Feed` tras actualizarse. Durante las pruebas de integración también detecté errores de sintaxis en firmas genéricas de `ResponseEntity<Map<String, String>>` que impedían compilar correctamente y verifiqué su corrección.
- **¿Cómo participé en decisiones e integración?**  
  Aporté el enfoque de validación y experiencia de consumo de la API en cada reunión: propuse el fallback automático del autor en comentarios al `username` del perfil activo y el desglose limpio de rutas REST (`/api/perfil`, `/api/publicaciones`, `/api/feed`). Integré mi código desde `feature/modulo-servicios-api` y ejecuté las pruebas de regresión completas antes de pasar a `main`.
- **¿Qué aprendí de otros integrantes?**  
  De Giovanni aprendí a confiar en el polimorfismo y en un modelo rico que hace que la capa de servicios sea concisa y expresiva. De Ludwin aprendí la utilidad de centralizar el manejo de excepciones con `@RestControllerAdvice` y de documentar criterios de aceptación claros antes de diseñar las pruebas.
- **¿Qué mejoraría al colaborar nuevamente?**  
  Complementaría la colección de Postman con pruebas automatizadas de integración usando `MockMvc` y JUnit 5 para poder ejecutar toda la batería de regresión con un solo comando `mvn test` en cada commit.
