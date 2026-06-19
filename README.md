# 🎯 AptitudeHub — Full Stack + AI Tutor

## 🚀 ONE COMMAND TO RUN

```bash
cd backend
mvn spring-boot:run
```
Then open → **http://localhost:8080**

That's it. The frontend is served directly by Spring Boot (Thymeleaf template).  
No separate frontend server needed. No npm. No nothing.

---

## 🤖 AI Tutor Setup (Groq)

1. Get a **free** Groq API key at → https://console.groq.com
2. Click the 🤖 **robot button** (bottom-right of the app)
3. Paste your key (`gsk_...`) and click **Save**
4. Ask anything — problem explanations, tricks, step-by-step solutions

The AI uses **LLaMA 3.3 70B** via Groq — completely free, very fast.

---

## 📁 Structure

```
aptitudehub2/
└── backend/
    ├── pom.xml
    └── src/main/
        ├── java/com/aptitudehub/
        │   ├── AptitudeHubApplication.java   ← Entry point
        │   ├── model/       User, Problem, UserProgress, DailyActivity
        │   ├── repository/  JPA repos
        │   ├── service/     AuthService, ProblemService, ProgressService
        │   ├── controller/  REST APIs + FrontendController (serves /)
        │   ├── config/      JWT, Security, DataSeeder
        │   └── dto/         ApiDTOs (no Lombok — pure Java)
        └── resources/
            ├── application.properties
            └── templates/
                └── index.html  ← Full frontend (HTML+CSS+JS + AI chat)
```

---

## 🔌 REST API

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/auth/register` | ❌ | Register |
| POST | `/api/auth/login` | ❌ | Login → JWT |
| GET | `/api/problems` | ❌ | All problems |
| GET | `/api/problems?topic=Area` | ❌ | Filter by topic |
| GET | `/api/problems?difficulty=Easy` | ❌ | Filter by level |
| GET | `/api/problems?q=rectangle` | ❌ | Search |
| GET | `/api/problems/daily` | ❌ | Daily challenge |
| GET | `/api/concepts` | ❌ | Topics + formulas |
| POST | `/api/progress/{id}/submit` | ✅ | Submit answer |
| GET | `/api/progress/stats` | ✅ | Stats + heatmap |

---

## ⚙️ Switch to MySQL (Production)

Edit `src/main/resources/application.properties`:
```properties
# Comment out H2 block, uncomment:
spring.datasource.url=jdbc:mysql://localhost:3306/aptitudehub
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

## 📦 Build JAR
```bash
cd backend
mvn clean package -DskipTests
java -jar target/aptitudehub-backend-1.0.0.jar
```
