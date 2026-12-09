# Etapa 1: compilar y empaquetar (proyecto Maven de un solo módulo)
FROM maven:3.9.11-eclipse-temurin-25 AS build
WORKDIR /workspace

# No se copian archivos de target/ ni configuraciones del IDE (.dockerignore).
COPY . .

# -DskipTests omite ejecutar pruebas, pero sí las compila.
RUN mvn -B -ntp -DskipTests package

# Etapa 2: imagen ligera para ejecutar la API (sin Maven ni compilador).
FROM eclipse-temurin:25-jre AS runtime
WORKDIR /app

COPY --from=build /workspace/target/insta-0.0.1-SNAPSHOT.jar /app/insta.jar

ENV SERVER_PORT=8080
EXPOSE 8080

# Usuario no privilegiado: la aplicación no necesita permisos de root.
USER 10001:10001

ENTRYPOINT ["java", "-jar", "/app/insta.jar"]