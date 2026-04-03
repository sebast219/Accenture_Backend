# 🎯 LECCIÓN 1: Outputs de Terraform
# Valores que queremos exponer después del deployment

# 🎯 LECCIÓN 2: Connection String (más importante)
output "mongodb_connection_string" {
  description = "MongoDB Atlas connection string for the application"
  value       = mongodbatlas_cluster.franchise_cluster.connection_strings[0].standard_srv
  sensitive   = true  # 🔴 Ocultar en logs
  
  # 🎯 LECCIÓN 3: Dependencia explícita
  depends_on = [
    mongodbatlas_database_user.franchise_user,
    mongodbatlas_project_ip_access_list.franchise_access
  ]
}

# 🎯 LECCIÓN 4: Cluster Information
output "cluster_name" {
  description = "MongoDB Atlas cluster name"
  value       = mongodbatlas_cluster.franchise_cluster.name
}

output "cluster_id" {
  description = "MongoDB Atlas cluster ID"
  value       = mongodbatlas_cluster.franchise_cluster.id
}

output "cluster_state" {
  description = "Current state of the cluster"
  value       = mongodbatlas_cluster.franchise_cluster.state_name
}

# 🎯 LECCIÓN 5: Project Information
output "project_id" {
  description = "MongoDB Atlas project ID"
  value       = mongodbatlas_project.franchise_project.id
}

output "project_name" {
  description = "MongoDB Atlas project name"
  value       = mongodbatlas_project.franchise_project.name
}

# 🎯 LECCIÓN 6: User Information (sin credenciales)
output "database_username" {
  description = "Database username"
  value       = mongodbatlas_database_user.franchise_user.username
  # 🎯 NOTA: Nunca exponer el password en outputs
}

# 🎯 LECCIÓN 7: URLs Útiles
output "mongodb_atlas_url" {
  description = "MongoDB Atlas console URL"
  value       = "https://cloud.mongodb.com/v2/${var.mongodb_atlas_org_id}#/clusters"
}

output "cluster_metrics_url" {
  description = "Direct URL to cluster metrics"
  value       = "https://cloud.mongodb.com/v2/${var.mongodb_atlas_org_id}#/metrics/clusters/${mongodbatlas_cluster.franchise_cluster.id}"
}

# 🎯 LECCIÓN 8: Environment Information
output "environment" {
  description = "Current environment"
  value       = var.environment
}

output "region" {
  description = "MongoDB Atlas region"
  value       = var.mongodb_region
}

# 🎯 LECCIÓN 9: Terraform State
output "terraform_state_file" {
  description = "Path to Terraform state file"
  value       = "terraform.tfstate"
}

# 🎯 LECCIÓN 10: Comandos útiles
output "next_steps" {
  description = "Next commands to run"
  value = <<-EOT
    1. Update your .env file with:
       MONGODB_URI=${mongodbatlas_cluster.franchise_cluster.connection_strings[0].standard_srv}
       
    2. Test connection:
       mongosh "${mongodbatlas_cluster.franchise_cluster.connection_strings[0].standard_srv}"
       
    3. Run your application:
       docker-compose up -d
  EOT
  sensitive = false
}
