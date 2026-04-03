# 🎯 LECCIÓN 1: Variables de Terraform
# Todas las configuraciones que pueden cambiar

variable "environment" {
  description = "Environment name (dev, staging, prod)"
  type        = string
  default     = "dev"
  
  # 🎯 LECCIÓN 2: Validation
  validation {
    condition     = contains(["dev", "staging", "prod"], var.environment)
    error_message = "Environment must be one of: dev, staging, prod."
  }
}

variable "aws_region" {
  description = "AWS region for resources"
  type        = string
  default     = "us-east-1"
}

# 🎯 LECCIÓN 3: Sensitive Variables (Secrets)
variable "mongodb_atlas_public_key" {
  description = "MongoDB Atlas public API key"
  type        = string
  sensitive   = false  # No es secreta, pero es API key
}

variable "mongodb_atlas_private_key" {
  description = "MongoDB Atlas private API key"
  type        = string
  sensitive   = true   # 🔴 SECRETO - no mostrar en outputs
}

variable "mongodb_atlas_org_id" {
  description = "MongoDB Atlas organization ID"
  type        = string
  sensitive   = false
}

variable "mongodb_region" {
  description = "MongoDB Atlas cloud region"
  type        = string
  default     = "US_EAST_1"
  
  validation {
    condition     = contains(["US_EAST_1", "US_WEST_2", "EU_WEST_1"], var.mongodb_region)
    error_message = "Region must be a valid MongoDB Atlas region."
  }
}

variable "db_username" {
  description = "Database username for the application"
  type        = string
  default     = "franchise_admin"
  
  validation {
    condition     = length(var.db_username) >= 3
    error_message = "Database username must be at least 3 characters."
  }
}

variable "db_password" {
  description = "Database password for the application"
  type        = string
  sensitive   = true   # 🔴 SECRETO
  
  validation {
    condition     = length(var.db_password) >= 8
    error_message = "Database password must be at least 8 characters."
  }
}

variable "atlas_access_cidr" {
  description = "CIDR block allowed to access MongoDB Atlas"
  type        = string
  default     = "127.0.0.1/32"
}
