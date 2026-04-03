# ============ BUILD STAGE ============
# Usamos Maven con Java 21 para compilar
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build

# Establecemos directorio de trabajo
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src

# Compilamos sin tests para más rápido en producción
RUN mvn clean package -DskipTests

# ============ RUNTIME STAGE ============
# Multi-stage optimización
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Seguridad - Non-root user
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Copiar solo el JAR
COPY --from=build /app/target/*.jar app.jar

# Health Check
HEALTHCHECK --interval=30s --timeout=3s \
  CMD wget -q --spider http://localhost:8080/actuator/health || exit 1

# Exponemos puerto
EXPOSE 8080

# ENTRYPOINT vs CMD
ENTRYPOINT ["java", "-jar", "app.jar"]
