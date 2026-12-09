# Insta — Simulación de Red Social (API REST en Java y Spring Boot)

Aplicación backend desarrollada en Java 25 y Spring Boot que simula el núcleo de publicaciones, interacciones y cálculo de relevancia de una red social estilo Instagram, aplicando arquitectura en capas, modelo de dominio rico (*Rich Model*), jerarquía sellada (`sealed`), *Template Method*, *Factory* e inversión de dependencias.

## Requisitos previos
- JDK 25 (o versión configurada en `pom.xml`)
- Apache Maven 3.9+ (o el wrapper incluido `mvnw.cmd` / `./mvnw`)
- Postman (versión de escritorio o con *Desktop Agent* activo para `localhost`)

## Compilación y ejecución

En Windows (PowerShell):
```powershell
# Compilar y verificar el proyecto
.\mvnw.cmd clean compile

# Arrancar el servidor en http://localhost:8080
.\mvnw.cmd spring-boot:run
```

En Linux / macOS / Git Bash:
```bash
./mvnw clean compile
./mvnw spring-boot:run
```

## Arquitectura por paquetes (`com.insta`)
- **`model`**: Dominio puro (`Publicable`, `Publicacion` sellada con *Template Method*, `PublicacionTexto`, `PublicacionImagen`, `PublicacionVideo`, `Perfil`, `Comentario`, `ResultadoPublicacion`, `Feed`).
- **`repository`**: Interfaces de persistencia y sus implementaciones en memoria seguras ante concurrencia (`ConcurrentHashMap`, `AtomicLong`, `AtomicReference`).
- **`config`**: Inyección explícita de beans hacia abstracciones (`AppConfig`).
- **`exception`**: Excepciones de dominio/negocio y manejador global `@RestControllerAdvice`.
- **`dto`**: Contratos JSON de entrada/salida con validaciones Jakarta Bean Validation.
- **`service`**: Patrón *Factory* (`PublicacionFactory`) y casos de uso (`PerfilService`, `FeedService`).
- **`controller`**: Endpoints REST para perfil, publicaciones y feed.

## Endpoints principales

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/perfil` | Consultar perfil activo |
| `PUT` | `/api/perfil` | Actualizar nombre y biografía |
| `POST` | `/api/publicaciones` | Crear publicación (`TEXTO`, `IMAGEN` o `VIDEO`) |
| `GET` | `/api/publicaciones/{id}` | Obtener detalle y comentarios de una publicación |
| `GET` | `/api/publicaciones/archivadas` | Listar publicaciones archivadas |
| `POST` | `/api/publicaciones/{id}/like` | Agregar *Me gusta* y recalcular relevancia |
| `DELETE` | `/api/publicaciones/{id}/like` | Quitar *Me gusta* y recalcular relevancia |
| `POST` | `/api/publicaciones/{id}/comentarios` | Agregar comentario por composición |
| `POST` | `/api/publicaciones/{id}/compartir` | Registrar compartido y recalcular estado |
| `POST` | `/api/publicaciones/{id}/visualizacion` | Registrar visualización (solo válido en `VIDEO`) |
| `PATCH` | `/api/publicaciones/{id}/archivar` | Archivar publicación (la retira del feed) |
| `PATCH` | `/api/publicaciones/{id}/desarchivar` | Restaurar publicación al feed |
| `DELETE` | `/api/publicaciones/{id}` | Eliminar publicación del repositorio y del feed |
| `GET` | `/api/feed` | Listar publicaciones procesadas |
| `GET` | `/api/feed/ranking` | Ranking descendente por relevancia |
| `GET` | `/api/feed/virales` | Filtrar publicaciones en estado `VIRAL` |

## Pruebas reproducibles con Postman
1. Abre Postman y haz clic en **Import**.
2. Selecciona el archivo `docs/insta-api.postman_collection.json`.
3. Con el servidor corriendo en `http://localhost:8080`, ejecuta las 23 peticiones en orden desde la carpeta **1. Perfil** hasta **4. Casos de Error**.

## Equipo de desarrollo
- **Módulo 1 (Dominio):** `@giovannidejesus479-rgb`
- **Módulo 2 (Infraestructura, Configuración, Excepciones y DTOs):** `@ludwincadmielsalinasluciano`
- **Módulo 3 (Servicios, Controladores REST y Pruebas API):** `@ElCharlzzz`

## Documentación técnica
- [Trabajo Escrito y Documentación Técnica Final](docs/Trabajo_Escrito_Simulador_Red_Social_Instagram_G1.md)
- [Diagramas UML y Cronograma (`docs/diagramas/`)](docs/diagramas/)
- [Colección de pruebas Postman (`docs/insta-api.postman_collection.json`)](docs/insta-api.postman_collection.json)
