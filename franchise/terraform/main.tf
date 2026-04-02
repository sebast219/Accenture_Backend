# 🎯 LECCIÓN 1: MongoDB Atlas Project
# Un proyecto puede contener múltiples clusters

resource "mongodbatlas_project" "franchise_project" {
  name   = "franchise-management-${var.environment}"
  org_id = var.mongodb_atlas_org_id
  
  # 🎯 LECCIÓN 2: Tags para organización
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}

# 🎯 LECCIÓN 3: MongoDB Atlas Cluster
# El corazón de nuestra infraestructura de base de datos

resource "mongodbatlas_cluster" "franchise_cluster" {
  project_id = mongodbatlas_project.franchise_project.id
  name       = "franchise-cluster-${var.environment}"

  # 🎯 LECCIÓN 4: Configuración del Cluster
  # Usamos M0 (free tier) para desarrollo
  
  cluster_type               = "REPLICASET"
  provider_name               = "TENANT"           # MongoDB Atlas
  backing_provider_name       = "AWS"
  provider_region_name        = var.mongodb_region
  provider_instance_size_name = "M0"              # Free tier
  
  # 🎯 LECCIÓN 5: Versión de MongoDB
  mongo_db_major_version = "7.0"
  
  # 🎯 LECCIÓN 6: Auto-scaling (para producción futura)
  # Auto-scaling {
  #   disk_gb_enabled = true
  #   compute {
  #     enabled          = true
  #     scale_down_enabled = true
  #   }
  # }
  
  # 🎯 LECCIÓN 7: Backup configuration
  backup_enabled = true
  
  # 🎯 LECCIÓN 8: Tags
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}

# 🎯 LECCIÓN 9: Database User
# Usuario específico para nuestra aplicación

resource "mongodbatlas_database_user" "franchise_user" {
  username           = var.db_username
  password           = var.db_password
  project_id         = mongodbatlas_project.franchise_project.id
  auth_database_name = "admin"
  
  # 🎯 LECCIÓN 10: Roles y permisos
  roles {
    role_name     = "readWrite"
    database_name = "franchisedb"
  }
  
  # 🎯 LECCIÓN 11: Scopes (dónde puede acceder)
  scopes {
    name = mongodbatlas_cluster.franchise_cluster.name
    type = "CLUSTER"
  }
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}

# 🎯 LECCIÓN 12: IP Access List
# Seguridad: quién puede conectarse a la base de datos

resource "mongodbatlas_project_ip_access_list" "franchise_access" {
  project_id = mongodbatlas_project.franchise_project.id
  
  # 🎯 LECCIÓN 13: Para desarrollo (RESTRINGIR en producción)
  cidr_block = "0.0.0.0/0"  # Permite cualquier IP
  comment    = "Allow all IPs for development - RESTRICT IN PRODUCTION"
  
  # 🎯 ALTERNATIVA para producción:
  # cidr_block = "YOUR_OFFICE_IP/32"  # Solo tu oficina
  # cidr_block = "10.0.0.0/8"       # Solo red corporativa
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}

# 🎯 LECCIÓN 14: Database (opcional)
# Crear la base de datos explícitamente

resource "mongodbatlas_database" "franchise_database" {
  project_id   = mongodbatlas_project.franchise_project.id
  cluster_name = mongodbatlas_cluster.franchise_cluster.name
  name         = "franchisedb"
  
  # 🎯 LECCIÓN 15: Collections (opcional)
  # Se crean automáticamente, pero podemos definir esquemas si queremos
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}
