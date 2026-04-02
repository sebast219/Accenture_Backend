# ============ BUILD STAGE ============
# Usamos Maven con Java 21 para compilar
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build

# Establecemos directorio de trabajo
WORKDIR /app

# 🎯 LECCIÓN 1: Cache de dependencias
# Copiamos solo pom.xml primero para aprovechar el cache de Docker
# Si pom.xml no cambia, no reinstala dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# 🎯 LECCIÓN 2: Copiar código y compilar
# Solo copiamos src después de las dependencias
# Así si cambiamos código, no reinstala todo
COPY src ./src

# Compilamos sin tests para más rápido en producción
RUN mvn clean package -DskipTests

# ============ RUNTIME STAGE ============
# 🎯 LECCIÓN 3: Multi-stage optimización
# Usamos una imagen más pequeña solo con JRE (no JDK)
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# 🎯 LECCIÓN 4: Seguridad - Non-root user
# Nunca ejecutar como root en producción
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# 🎯 LECCIÓN 5: Copiar solo el JAR
# Del stage de build, copiamos solo el artefacto final
COPY --from=build /app/target/*.jar app.jar

# 🎯 LECCIÓN 6: Health Check
# Docker puede verificar si la app está viva
HEALTHCHECK --interval=30s --timeout=3s \
  CMD wget -q --spider http://localhost:8080/actuator/health || exit 1

# Exponemos puerto
EXPOSE 8080

# 🎯 LECCIÓN 7: ENTRYPOINT vs CMD
# ENTRYPOINT es el comando principal, CMD son argumentos por defecto
ENTRYPOINT ["java", "-jar", "app.jar"]
