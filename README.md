# JCEF Demo - Developer Onboarding

This project is a desktop app stack with:
- **Desktop shell:** Java + JCEF (Chromium window)
- **Frontend:** Angular
- **Backend:** Spring Boot REST API

The desktop app opens Chromium and loads the Angular app. Angular calls Spring Boot APIs.

## Project structure

| Path | Purpose |
| --- | --- |
| `backend/` | Spring Boot API (`/api/*`) |
| `frontend/` | Angular application |
| `desktop/` | JCEF launcher (native desktop window) |
| `pom.xml` | Parent Maven project |

## Prerequisites

- Java 17+
- Node.js + npm
- Maven (or use included `./mvnw`)

## First-time setup

```bash
cd frontend && npm install
```

## Run in development mode (recommended)

Use **3 terminals**:

1. Backend (Spring Boot):
```bash
./mvnw -pl backend spring-boot:run
```

2. Frontend (Angular dev server with proxy + auto refresh):
```bash
cd frontend && npm start
```

3. Desktop app (JCEF):
```bash
./mvnw -pl desktop exec:java
```

Default URLs:
- Angular dev server: `http://localhost:4200`
- Spring Boot API: `http://localhost:8080`
- Desktop loads: `http://localhost:4200`

You can override the desktop URL:
```bash
./mvnw -pl desktop exec:java -Ddesktop.startUrl=http://localhost:4200
```

## Angular auto-refresh workflow

`npm start` runs `ng serve --proxy-config proxy.conf.json`.

What you get:
- Live reload on file save
- `/api/*` requests proxied to `http://localhost:8080` (no CORS pain in frontend code)

Frontend proxy config is in:
- `frontend/proxy.conf.json`

## Existing sample API

`GET /api/hello` returns:
```json
{ "message": "Hello from Spring Boot!" }
```

Controller location:
- `backend/src/main/java/com/demo/descktop/HelloController.java`

## How to create a new API

1. Add a new controller (or method) under:
   - `backend/src/main/java/com/demo/descktop/`
2. Use a route under `/api/...` (example: `/api/users`).
3. Return a DTO/POJO/Map as JSON.
4. If needed for desktop/dev frontend, keep CORS/proxy compatibility.
5. Add/update backend tests in:
   - `backend/src/test/java/com/demo/descktop/`

Example:
```java
@GetMapping("/api/status")
public Map<String, String> status() {
    return Map.of("status", "ok");
}
```

Then call it from Angular with `HttpClient` using a relative path:
- `this.http.get('/api/status')`

## Build / package

### Backend package
```bash
./mvnw -pl backend clean package
```
Output jar:
- `backend/target/backend-0.0.1-SNAPSHOT.jar`

Run packaged backend:
```bash
java -jar backend/target/backend-0.0.1-SNAPSHOT.jar
```

### Frontend package
```bash
cd frontend && npm run build
```
Build output:
- `frontend/dist/frontend/`

### Desktop package
```bash
./mvnw -pl desktop clean package
```
This creates desktop module artifacts. For local execution, continue using:
```bash
./mvnw -pl desktop exec:java
```

## Useful checks

Backend tests:
```bash
./mvnw -pl backend test
```

Frontend tests:
```bash
cd frontend && npm test
```

## Troubleshooting

- If Angular cannot reach API, ensure backend is running on `:8080`.
- If desktop opens but shows nothing, ensure Angular dev server is running on `:4200`.
- First JCEF start may take longer due to native dependency download/extraction.
