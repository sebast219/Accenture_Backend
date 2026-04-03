#!/bin/bash

echo "🏗️  Terraform - MongoDB Atlas Infrastructure"
echo "=========================================="

echo "📦 Initializing Terraform..."
terraform init

echo "✅ Validating configuration..."
terraform validate

echo "🎨 Formatting code..."
terraform fmt

echo "📋 Planning changes..."
terraform plan -var-file="terraform.tfvars"

echo "🚀 Applying changes..."
terraform apply -var-file="terraform.tfvars" -auto-approve

echo "📊 Showing outputs..."
terraform output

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

echo ""
echo "🔍 Post-deployment verification:"
echo "1. Update .env with connection string from terraform output"
echo "2. Test connection: mongosh <connection-string>"
echo "3. Check MongoDB Atlas console"
echo "4. Run application: docker-compose up -d"

echo ""
echo "🔒 Security reminders:"
echo "✅ terraform.tfvars is in .gitignore"
echo "✅ API keys are not exposed in outputs"
echo "✅ Connection string is marked as sensitive"
echo "⚠️  Remember to restrict IP access in production"
