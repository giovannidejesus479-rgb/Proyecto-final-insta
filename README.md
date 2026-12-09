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