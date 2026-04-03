# 🏗️ Terraform para MongoDB Atlas

## 📋 Requisitos Previos

1. **Cuenta en MongoDB Atlas** (gratuita)
2. **Terraform instalado** (v1.0+)
3. **API Keys de MongoDB Atlas**

## 🔑 Obtener API Keys de MongoDB Atlas

1. Iniciar sesión en [MongoDB Atlas](https://cloud.mongodb.com/)
2. Click en tu perfil → **Access Manager**
3. **Create API Key**
4. Copiar **Public Key** y **Private Key**
5. Obtener **Organization ID** desde Settings → Organization Settings

## 🚀 Configuración Rápida

### 1. Configurar Variables
```bash
# Copiar template
cp terraform/terraform.tfvars.example terraform/terraform.tfvars

# Editar con tus credenciales
nano terraform/terraform.tfvars
```

### 2. Ejecutar Terraform
```bash
cd terraform

# Inicializar
terraform init

# Planificar cambios
terraform plan -var-file="terraform.tfvars"

# Aplicar cambios
terraform apply -var-file="terraform.tfvars"
```

### 3. Obtener Connection String
```bash
# Mostrar outputs
terraform output mongodb_connection_string
```

## 📁 Estructura de Archivos

```
terraform/
├── provider.tf              # Configuración de providers
├── variables.tf             # Definición de variables
├── main.tf                 # Recursos principales
├── outputs.tf              # Valores de salida
├── terraform.tfvars.example # Template de variables
├── terraform.tfvars        # Variables reales (no commitear)
├── .gitignore             # Archivos ignorados
└── terraform-commands.sh  # Comandos útiles
```

## 🎯 Qué se Crea

### Recursos en MongoDB Atlas:
- ✅ **Project**: franchise-management-{environment}
- ✅ **Cluster**: franchise-cluster-{environment} (M0 free tier)
- ✅ **Database User**: franchise_admin
- ✅ **Database**: franchisedb
- ✅ **IP Access List**: configurable por `atlas_access_cidr` (restringido por defecto)

### Configuración de Seguridad:
- 🔒 **Backup enabled**
- 🔒 **Auto-index creation**
- 🔒 **Role-based access control**

## 🔧 Comandos Útiles

```bash
# Verificar estado
terraform show

# Destruir infraestructura
terraform destroy -var-file="terraform.tfvars"

# Actualizar un recurso específico
terraform plan -target=mongodbatlas_cluster.franchise_cluster

# Importar recurso existente
terraform import mongodbatlas_project.franchise_project <project_id>
```

## 🌐 Integración con la Aplicación

1. **Actualizar .env:**
```bash
MONGODB_URI=$(terraform output -raw mongodb_connection_string)
```

2. **Probar conexión:**
```bash
mongosh "$(terraform output -raw mongodb_connection_string)"
```

3. **Iniciar aplicación:**
```bash
docker-compose up -d
```

## 🔒 Consideraciones de Producción

- Definir `atlas_access_cidr` con la IP/rango de red permitido
- Usar cluster M10+ en lugar de M0
- Configurar auto-scaling
- Habilitar encryption at rest
- Configurar monitoring y alerting

## 📊 Costos

- **M0 Cluster**: Gratis (512MB RAM, 0.5GB storage)
- **M2 Cluster**: $9/mes (2GB RAM, 10GB storage)
- **M10 Cluster**: $25/mes (2GB RAM, 10GB storage, mejor performance)

## 🆘 Troubleshooting

### Error: "Organization not found"
- Verificar `mongodb_atlas_org_id` en terraform.tfvars

### Error: "Invalid API key"
- Verificar que las API keys tengan permisos correctos

### Error: "Cluster already exists"
- Importar cluster existente o cambiar nombre

### Error: "IP access denied"
- Verificar `cidr_block` en IP access list

## 📚 Documentación Adicional

- [MongoDB Terraform Provider](https://registry.terraform.io/providers/mongodb/mongodbatlas/latest/docs)
- [MongoDB Atlas Documentation](https://docs.atlas.mongodb.com/)
- [Terraform Best Practices](https://www.terraform.io/docs/cloud-docs/index.html)
