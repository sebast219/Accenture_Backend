#!/bin/bash

echo "🐳 Franchise API - Docker Commands"
echo "=================================="

echo "📦 Building Docker image..."
docker-compose build

echo "🚀 Starting services..."
docker-compose up -d

echo "🔍 Checking services status..."
docker-compose ps

echo "📋 Showing application logs..."
docker-compose logs -f franchise-api

echo "📋 Showing MongoDB logs..."
docker-compose logs -f mongo

echo "🔧 Entering application container..."
docker-compose exec franchise-api sh

echo "💾 Entering MongoDB shell..."
docker-compose exec mongo mongosh franchisedb

echo "🛑 Stopping services..."
docker-compose down

echo "🧹 Stopping and cleaning volumes..."
docker-compose down -v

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
