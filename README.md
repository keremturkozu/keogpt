# KeoGPT - AI Chatbot

ChatGPT benzeri bir AI chatbot uygulaması. React, Bootstrap, Spring Boot ve MongoDB kullanılarak geliştirilmiştir.

## Teknolojiler

- **Frontend**: React, Bootstrap
- **Backend**: Spring Boot
- **Database**: MongoDB
- **AI Integration**: OpenAI API

## Kurulum

### Ön Gereksinimler
- Java 17+
- Node.js 16+
- MongoDB
- OpenAI API anahtarı

### Backend (Spring Boot)
```bash
cd backend
./mvnw clean compile
./mvnw spring-boot:run
```

### Frontend (React)
```bash
cd frontend

# NPM cache sorunu varsa:
sudo chown -R $(whoami) ~/.npm
# veya
npm cache clean --force

npm install
npm start
```

### Database
MongoDB'yi kurun ve başlatın:

**macOS (Homebrew ile):**
```bash
# MongoDB kurulumu
brew tap mongodb/brew
brew install mongodb-community

# MongoDB'yi başlatın
brew services start mongodb/brew/mongodb-community
```

**Alternatif kurulum:**
```bash
# MongoDB Community Server'ı manuel indirin
# https://www.mongodb.com/try/download/community

# Veya Docker ile:
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

### OpenAI API Anahtarı
`backend/src/main/resources/application.properties` dosyasında:
```
openai.api.key=your-openai-api-key-here
```

## Özellikler

- Gerçek zamanlı chat
- Mesaj geçmişi
- AI destekli yanıtlar
- Modern ve responsive tasarım
