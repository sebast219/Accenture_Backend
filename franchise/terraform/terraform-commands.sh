#!/bin/bash

# 🎯 LECCIÓN 1: Terraform Commands Script
# Guarda como terraform-commands.sh y hazlo ejecutable: chmod +x terraform-commands.sh

echo "🏗️  Terraform - MongoDB Atlas Infrastructure"
echo "=========================================="

# 🎯 LECCIÓN 2: Inicialización
echo "📦 Initializing Terraform..."
terraform init

# 🎯 LECCIÓN 3: Validar configuración
echo "✅ Validating configuration..."
terraform validate

# 🎯 LECCIÓN 4: Formatear código
echo "🎨 Formatting code..."
terraform fmt

# 🎯 LECCIÓN 5: Plan (dry run)
echo "📋 Planning changes..."
terraform plan -var-file="terraform.tfvars"

# 🎯 LECCIÓN 6: Apply (ejecución)
echo "🚀 Applying changes..."
terraform apply -var-file="terraform.tfvars" -auto-approve

# 🎯 LECCIÓN 7: Mostrar outputs
echo "📊 Showing outputs..."
terraform output

# 🎯 LECCIÓN 8: Comandos útiles adicionales
echo ""
echo "🔧 Additional commands:"
echo ""
echo "💾 Show state:"
echo "   terraform show"
echo ""
echo "📋 Plan with target:"
echo "   terraform plan -target=mongodbatlas_cluster.franchise_cluster"
echo ""
echo "🔄 Import existing resource:"
echo "   terraform import mongodbatlas_project.franchise_project <project_id>"
echo ""
echo "🗑️  Destroy all:"
echo "   terraform destroy -var-file='terraform.tfvars' -auto-approve"
echo ""
echo "📊 Refresh state:"
echo "   terraform refresh"
echo ""
echo "🔍 Taint resource (force recreation):"
echo "   terraform taint mongodbatlas_cluster.franchise_cluster"

# 🎯 LECCIÓN 9: Verificación post-deployment
echo ""
echo "🔍 Post-deployment verification:"
echo "1. Update .env with connection string from terraform output"
echo "2. Test connection: mongosh <connection-string>"
echo "3. Check MongoDB Atlas console"
echo "4. Run application: docker-compose up -d"

# 🎯 LECCIÓN 10: Security reminders
echo ""
echo "🔒 Security reminders:"
echo "✅ terraform.tfvars is in .gitignore"
echo "✅ API keys are not exposed in outputs"
echo "✅ Connection string is marked as sensitive"
echo "⚠️  Remember to restrict IP access in production"
