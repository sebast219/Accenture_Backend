# 🎯 LECCIÓN 1: Provider Configuration
# Define qué servicios vamos a usar

terraform {
  required_version = ">= 1.0"  # Versión mínima de Terraform
  
  required_providers {
    # 🎯 MongoDB Atlas Provider
    mongodbatlas = {
      source  = "mongodb/mongodbatlas"
      version = "~> 1.14"  # Versión estable
    }
    
    # 🎯 AWS Provider (para networking futuro)
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

# 🎯 LECCIÓN 2: Provider Configuration
# Autenticación con MongoDB Atlas

provider "mongodbatlas" {
  public_key  = var.mongodb_atlas_public_key   # API Key pública
  private_key = var.mongodb_atlas_private_key  # API Key privada (secreta)
}

# 🎯 LECCIÓN 3: AWS Provider (opcional, para futuro)
# Útil si necesitas VPC, security groups, etc.

provider "aws" {
  region = var.aws_region
}
