# ================================
# Etapa 1: Construcción (Build)
# ================================
FROM maven:3.9.6-eclipse-temurin-25 AS builder

WORKDIR /app

# Copiar configuración de dependencias primero para aprovechar la caché de Docker
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar código fuente y compilar el JAR omitiendo tests para acelerar el build
COPY src ./src
RUN mvn clean package -DskipTests

# ================================
# Etapa 2: Imagen Final Liviana (Runtime)
# ================================
FROM eclipse-temurin:25-jre-alpine

WORKDIR /app

# Crear usuario sin privilegios por seguridad
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Copiar únicamente el archivo JAR generado en la etapa de construcción
COPY --from=builder /app/target/*.jar app.jar

# Puerto expuesto por la aplicación
EXPOSE 8080

# Parámetros optimizados para contenedores y arranque
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]