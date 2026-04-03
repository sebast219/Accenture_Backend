
resource "mongodbatlas_project" "franchise_project" {
  name   = "franchise-management-${var.environment}"
  org_id = var.mongodb_atlas_org_id
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}


resource "mongodbatlas_cluster" "franchise_cluster" {
  project_id = mongodbatlas_project.franchise_project.id
  name       = "franchise-cluster-${var.environment}"

  
  cluster_type               = "REPLICASET"
  provider_name               = "TENANT"           # MongoDB Atlas
  backing_provider_name       = "AWS"
  provider_region_name        = var.mongodb_region
  provider_instance_size_name = "M0"              # Free tier
  
  mongo_db_major_version = "7.0"
  
  
  backup_enabled = true
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}


resource "mongodbatlas_database_user" "franchise_user" {
  username           = var.db_username
  password           = var.db_password
  project_id         = mongodbatlas_project.franchise_project.id
  auth_database_name = "admin"
  
  roles {
    role_name     = "readWrite"
    database_name = "franchisedb"
  }
  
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


resource "mongodbatlas_project_ip_access_list" "franchise_access" {
  project_id = mongodbatlas_project.franchise_project.id
  
  cidr_block = var.atlas_access_cidr
  comment    = "Restricted network access for MongoDB Atlas"
  
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}


resource "mongodbatlas_database" "franchise_database" {
  project_id   = mongodbatlas_project.franchise_project.id
  cluster_name = mongodbatlas_cluster.franchise_cluster.name
  name         = "franchisedb"
  
  
  tags = {
    Environment = var.environment
    Project     = "franchise-management"
    ManagedBy   = "terraform"
  }
}
