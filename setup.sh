#!/bin/bash

echo "🚀 KeoGPT Kurulum Scripti"
echo "========================="

# Backend kurulumu
echo "📦 Backend kurulumu başlatılıyor..."
cd backend

# Maven wrapper'ı çalıştırılabilir yap
chmod +x mvnw

# Bağımlılıkları indir
echo "📥 Maven bağımlılıkları indiriliyor..."
./mvnw clean install -DskipTests

echo "✅ Backend kurulumu tamamlandı!"
echo ""

# Frontend kurulumu
echo "📦 Frontend kurulumu başlatılıyor..."
cd ../frontend

# Node modules kurulumu
echo "📥 NPM bağımlılıkları indiriliyor..."
npm install

echo "✅ Frontend kurulumu tamamlandı!"
echo ""

echo "🎉 Kurulum tamamlandı!"
echo ""
echo "📋 Çalıştırma talimatları:"
echo "1. MongoDB'yi başlatın: mongod"
echo "2. Backend'i başlatın: cd backend && ./mvnw spring-boot:run"
echo "3. Frontend'i başlatın: cd frontend && npm start"
echo ""
echo "⚠️  Önemli: OpenAI API anahtarınızı backend/src/main/resources/application.properties dosyasında ayarlayın!"
echo "   openai.api.key=your-openai-api-key-here"
