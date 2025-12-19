# Full-Stack Chat Application

A modern, real-time chat application built with **Spring Boot 3.5.9**, **React (TypeScript)**, and **Neo4j**. The entire stack is containerized and orchestrated via Docker Compose for seamless deployment.

## 🏗 Project Structure

```
chat-app/
├── docker-compose.yml          # Orchestrates Frontend, Backend, and Neo4j
├── backend/                    # Spring Boot API (Java 17)
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
└── frontend/                   # React + TypeScript + Vite
    ├── Dockerfile
    ├── package.json
    └── src/
```

## ⚡ Tech Stack

- **Backend:** Java 17, Spring Boot 3.5.9, Spring Data Neo4j, JWT Authentication (JJWT)
- **Frontend:** React 19, TypeScript, Tailwind CSS, Vite
- **Database:** Neo4j 5.15.0 (Graph Database)
- **Infrastructure:** Docker & Docker Compose

## 🚀 Getting Started

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) installed and running
- (Optional) Java 17 and Node.js 18+ if you wish to run services locally without Docker

### Running with Docker Compose (Recommended)

1. **Clone the repository:**
   ```bash
   git clone https://github.com/AbderaoufSouissi/chat-app
   cd chat-app
   ```

2. **Start the application:**
   
   Run the following command in the root `/chat-app` directory:
   ```bash
   docker-compose up --build
   ```
   
   *The `--build` flag ensures that any changes to your Java or React code are rebuilt into the containers.*

3. **Access the Services:**
   - **Frontend:** [http://localhost:5173](http://localhost:5173)
   - **Backend API:** [http://localhost:8080](http://localhost:8080)
   - **Neo4j Browser:** [http://localhost:7474](http://localhost:7474)
     - Username: `username`
     - Password: `password`

4. **Stop the application:**
   
   Press `Ctrl+C` or run:
   ```bash
   docker-compose down
   ```

---

## 🛠 Configuration & Environment Variables

The `docker-compose.yml` file pre-configures the environment for you. Below are the key configurations:

### Backend Configuration

The backend connects to the Neo4j container using the internal Docker network service name `neo4j` (not `localhost`).

| Variable | Value | Description |
|----------|-------|-------------|
| `SPRING_NEO4J_URI` | `bolt://neo4j:7687` | Internal Docker network URI |
| `SPRING_NEO4J_AUTHENTICATION_USERNAME` | `username` | Database username |
| `SPRING_NEO4J_AUTHENTICATION_PASSWORD` | `username` | Database password |
| `JWT_SECRET` | `your_super_long_secret_key...` | Secret key for JWT signing |

### Frontend Configuration

The frontend runs in the browser and communicates with the backend via `localhost:8080`.

| Variable | Value | Description |
|----------|-------|-------------|
| `VITE_API_URL` | `http://localhost:8080` | Backend API endpoint |

---

## 🧪 Application Features & Testing Flow

1. **User Registration:**
   - Navigate to the Register page
   - Create a new account (email must be unique)

2. **Login:**
   - Log in with your credentials
   - Upon success, you receive an Access Token (5 min validity) and a Refresh Token

3. **Chat Interface:**
   - Type messages to interact with the Mock AI
   - **Gen-UI Feature:** Type the word **"button"** in your prompt (e.g., *"Show me a button"*) and the system will render a dynamic UI component inside the chat bubble

4. **Data Persistence:**
   - Refresh the page - your conversation history is automatically loaded from Neo4j

5. **Token Refresh:**
   - The frontend automatically handles 401 errors by using the refresh token to get a new session without logging you out

---

## 📝 Development Notes

If you prefer to run services individually without Docker Compose:

### 1. Run Neo4j (Docker Only)
```bash
docker run -d \
  --name neo4j-local \
  -p 7474:7474 \
  -p 7687:7687 \
  -e NEO4J_AUTH=neo4j/password \
  neo4j:5.15.0
```

### 2. Run Backend
```bash
cd backend
# Ensure application.properties uses bolt://localhost:7687
./mvnw spring-boot:run
```

### 3. Run Frontend
```bash
cd frontend
npm install
npm run dev
```

---

## 🐳 Docker Configuration Files

### Root: `docker-compose.yml`

Place this file in `/chat-app/`:

```yaml
version: '3.8'

services:
  # --- Database ---
  neo4j:
    image: neo4j:5.15.0
    container_name: chat-neo4j
    ports:
      - "7474:7474"  # HTTP
      - "7687:7687"  # Bolt
    environment:
      - NEO4J_AUTH=neo4j/password
    volumes:
      - neo4j_data:/data

  # --- Backend ---
  backend:
    build: ./backend
    container_name: chat-backend
    ports:
      - "8080:8080"
    environment:
      - SPRING_NEO4J_URI=bolt://neo4j:7687
      - SPRING_NEO4J_AUTHENTICATION_USERNAME=username
      - SPRING_NEO4J_AUTHENTICATION_PASSWORD=password
      - JWT_SECRET=your_super_long_secret_key_for_signing_jwt_tokens_123456
    depends_on:
      - neo4j
    restart: on-failure

  # --- Frontend ---
  frontend:
    build: ./frontend
    container_name: chat-frontend
    ports:
      - "5173:5173"
    environment:
      - VITE_API_URL=http://localhost:8080
    depends_on:
      - backend

volumes:
  neo4j_data:
```

### Backend: `backend/Dockerfile`

```dockerfile
# Use Maven with Java 17 to build
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

# Skip tests to speed up build, run clean package
RUN mvn clean package -DskipTests

# Use a lightweight JDK 17 for running
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Frontend: `frontend/Dockerfile`

```dockerfile
# Node environment
FROM node:18-alpine
WORKDIR /app

COPY package*.json ./
RUN npm install

COPY . .

# Expose Vite port
EXPOSE 5173

# Run Vite with --host to allow access from outside the container
CMD ["npm", "run", "dev", "--", "--host"]
```

---

## 🔧 Troubleshooting

### Backend can't connect to Neo4j
- Ensure Neo4j container is running: `docker ps`
- Check logs: `docker logs chat-backend`
- Verify the URI uses `bolt://neo4j:7687` (not `localhost`)

### Frontend can't reach Backend
- Ensure backend is running on port 8080
- Check browser console for CORS errors
- Verify `VITE_API_URL` environment variable

### Port conflicts
- If ports 5173, 8080, 7474, or 7687 are already in use, modify the port mappings in `docker-compose.yml`

---


## 👤 Author

**Your Name**
- GitHub: [@AbderaoufSouissi](https://github.com/AbderaoufSouissi)

---
