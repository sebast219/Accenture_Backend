#!/bin/bash

# 🎯 LECCIÓN: Script de Docker Commands
# Guarda esto como docker-commands.sh y hazlo ejecutable con: chmod +x docker-commands.sh

echo "🐳 Franchise API - Docker Commands"
echo "=================================="

# 🎯 COMANDO 1: Build de la imagen
echo "📦 Building Docker image..."
docker-compose build

# 🎯 COMANDO 2: Iniciar servicios
echo "🚀 Starting services..."
docker-compose up -d

# 🎯 COMANDO 3: Verificar estado
echo "🔍 Checking services status..."
docker-compose ps

# 🎯 COMANDO 4: Ver logs de la app
echo "📋 Showing application logs..."
docker-compose logs -f franchise-api

# 🎯 COMANDO 5: Ver logs de MongoDB
echo "📋 Showing MongoDB logs..."
docker-compose logs -f mongo

# 🎯 COMANDO 6: Entrar al container de la app
echo "🔧 Entering application container..."
docker-compose exec franchise-api sh

# 🎯 COMANDO 7: Entrar a MongoDB shell
echo "💾 Entering MongoDB shell..."
docker-compose exec mongo mongosh franchisedb

# 🎯 COMANDO 8: Detener servicios
echo "🛑 Stopping services..."
docker-compose down

# 🎯 COMANDO 9: Detener y limpiar volúmenes
echo "🧹 Stopping and cleaning volumes..."
docker-compose down -v

# 🎯 COMANDO 10: Reconstruir desde cero
echo "🔄 Rebuilding from scratch..."
docker-compose down -v --rmi all
docker-compose build --no-cache
docker-compose up -d

echo ""
echo "✅ Commands ready! Use them individually as needed."
echo ""
echo "🌐 Access points:"
echo "   - API: http://localhost:8080"
echo "   - Swagger: http://localhost:8080/swagger-ui.html"
echo "   - Health: http://localhost:8080/actuator/health"
echo "   - Mongo UI: http://localhost:8081"
