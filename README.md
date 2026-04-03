# 🏢 Franchise Management API

API REST reactiva para gestión de franquicias, sucursales y productos.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-green)
![MongoDB](https://img.shields.io/badge/MongoDB-7.0-green)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![Terraform](https://img.shields.io/badge/Terraform-Ready-blue)

## 📋 Tabla de Contenidos

- [Arquitectura](#arquitectura)
- [Tecnologías](#tecnologías)
- [Requisitos](#requisitos)
- [Instalación](#instalación)
- [Endpoints](#endpoints)
- [Testing](#testing)
- [Despliegue](#despliegue)

## 🏗️ Arquitectura

Este proyecto sigue los principios de **Clean Architecture**:

```
┌─────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE                        │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐     │
│  │ Controllers │  │  MongoDB    │  │   Config    │     │
│  └──────┬──────┘  └──────┬──────┘  └─────────────┘     │
├─────────┼────────────────┼──────────────────────────────┤
│         │   APPLICATION  │                              │
│         │  ┌─────────────▼──────┐                       │
│         └──►    Use Cases       │                       │
│            └─────────────┬──────┘                       │
├──────────────────────────┼──────────────────────────────┤
│                   DOMAIN │                              │
│            ┌─────────────▼──────┐                       │
│            │  Entities/Models   │                       │
│            │   Repositories     │                       │
│            └────────────────────┘                       │
└─────────────────────────────────────────────────────────┘
```

## 🛠️ Tecnologías

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| Java | 21 | Lenguaje principal |
| Spring Boot | 4.0.x | Framework base |
| Spring WebFlux | 4.0.x | Programación reactiva |
| MongoDB Reactive | 7.0 | Base de datos |
| Docker | 24.x | Contenedores |
| Terraform | 1.6.x | IaC |

## 📦 Requisitos

- Java 21+
- Maven 3.9+
- Docker 24+
- Docker Compose 2+
- (Opcional) Terraform 1.6+

## 🚀 Instalación

### Opción 1: Docker Compose (Recomendado)

```bash
# Clonar repositorio
git clone https://github.com/sebast219/accentureprubea.git
cd accentureprubea

# Iniciar servicios
docker-compose up -d

# Verificar estado
docker-compose ps

# Ver logs
docker-compose logs -f franchise-api
```

### Opción 2: Local con MongoDB externo

```bash
# Configurar variables de entorno
export MONGODB_URI=mongodb://localhost:27017/franchisedb

# Compilar
mvn clean package -DskipTests

# Ejecutar
java -jar target/franchise-0.0.1-SNAPSHOT.jar
```

### Opción 3: Terraform + Cloud

```bash
cd terraform

# Inicializar
terraform init

# Crear archivo de variables
cp terraform.tfvars.example terraform.tfvars
# Editar terraform.tfvars con tus credenciales

# Planificar
terraform plan

# Aplicar
terraform apply
```

## 📡 Endpoints

### Franquicias

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/franchises` | Crear franquicia |
| `PUT` | `/api/franchises/{id}/name` | Actualizar nombre |
| `POST` | `/api/franchises/{id}/branches` | Agregar sucursal |
| `GET` | `/api/franchises/{id}/top-products` | Top productos por sucursal |

### Sucursales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `PUT` | `/api/branches/{id}/name` | Actualizar nombre |
| `POST` | `/api/branches/{id}/products` | Agregar producto |
| `DELETE` | `/api/branches/{branchId}/products/{productId}` | Eliminar producto |

### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `PATCH` | `/api/products/{id}/stock` | Actualizar stock |
| `PUT` | `/api/products/{id}/name` | Actualizar nombre |

### Ejemplos cURL

```bash
# Crear franquicia
curl -X POST http://localhost:8080/api/franchises \
  -H "Content-Type: application/json" \
  -d '{"name": "McDonald'\''s"}'

# Agregar sucursal
curl -X POST http://localhost:8080/api/franchises/{franchiseId}/branches \
  -H "Content-Type: application/json" \
  -d '{"name": "Sucursal Centro"}'

# Agregar producto
curl -X POST http://localhost:8080/api/branches/{branchId}/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Big Mac", "stock": 100}'

# Top productos
curl http://localhost:8080/api/franchises/{franchiseId}/top-products
```

## 🧪 Testing

```bash
# Ejecutar todos los tests
mvn test

# Con cobertura
mvn test jacoco:report

# Ver reporte
open target/site/jacoco/index.html
```

## 📊 Swagger UI

Documentación interactiva disponible en:
- **Local:** http://localhost:8080/swagger-ui.html
- **API Docs:** http://localhost:8080/v3/api-docs

## 🐳 Docker Commands

```bash
# Build imagen
docker build -t franchise-api .

# Ejecutar solo la app
docker run -p 8080:8080 \
  -e MONGODB_URI=mongodb://host.docker.internal:27017/franchisedb \
  franchise-api

# Parar servicios
docker-compose down

# Limpiar volúmenes
docker-compose down -v
```

## 🏗️ Terraform Commands

```bash
cd terraform

# Inicializar
terraform init

# Planificar
terraform plan -var-file="terraform.tfvars"

# Aplicar
terraform apply -var-file="terraform.tfvars"

# Obtener connection string
terraform output mongodb_connection_string
```

## ☁️ Despliegue de API en Kubernetes

Se incluyen manifiestos base en `deploy/k8s/`:

- `deployment.yaml` (API con probes de salud)
- `service.yaml` (exposición por `LoadBalancer`)
- `secret.example.yaml` (plantilla para `MONGODB_URI`)

Aplicación rápida:

```bash
kubectl apply -f deploy/k8s/secret.example.yaml
kubectl apply -f deploy/k8s/deployment.yaml
kubectl apply -f deploy/k8s/service.yaml
```

## 🔁 CI/CD

Se agregó pipeline de GitHub Actions en `.github/workflows/ci.yml` para:
- ejecutar pruebas (`mvn test`)
- construir artefacto (`mvn package`)
- validar build de imagen Docker

## 📁 Estructura del Proyecto

```
├── src/
│   ├── main/
│   │   ├── java/com/franchise/
│   │   │   ├── domain/          # Entidades y repositorios
│   │   │   ├── application/     # Casos de uso
│   │   │   └── infrastructure/  # Controllers, config, persistence
│   │   └── resources/
│   │       └── application.yml
│   └── test/                    # Unit tests
├── terraform/                   # Infrastructure as Code
├── Dockerfile
├── docker-compose.yml
└── README.md
```

## 👨‍💻 Autor

**Sebastian** - [GitHub](https://github.com/sebast219)

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.
