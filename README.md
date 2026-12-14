# URL Shortner

A URL-shortening service built with Java 21, Spring Boot, PostgreSQL, and Caffeine, with a standalone HTML/CSS/JavaScript frontend.

## Features

- Create short links for HTTP or HTTPS destinations.
- Set an optional expiration time; links default to 10 minutes.
- Redirect links with cached lookups and return errors for expired or missing links.
- Deploy the frontend and backend independently.

## Run locally

Requires Java 21 and Python 3 to serve the frontend.

1. Start the backend:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   On Linux/macOS, use `./mvnw spring-boot:run`. The API listens on port `8080`. Local storage defaults to in-memory H2 and is lost on restart.

2. Set `apiBaseUrl` in [frontend/config.js](frontend/config.js) to `http://localhost:8080`. It points to the deployed OCI API by default.
3. In another terminal, serve the frontend:

   ```powershell
   cd frontend
   python -m http.server 5500
   ```

4. Open `http://localhost:5500`.

### PostgreSQL configuration

Create a database and set these environment variables for the backend process:

| Variable | Value |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://127.0.0.1:5432/urlshortener` |
| `SPRING_DATASOURCE_USERNAME` | Your database username |
| `SPRING_DATASOURCE_PASSWORD` | Your database password |
| `FRONTEND_ORIGIN` | Exact frontend origin; defaults to `http://localhost:5500` |

Keep credentials outside the repository.

## API

| Method | Endpoint | Purpose |
| --- | --- | --- |
| POST | `/api/create` | Create a short link |
| POST | `/api/getUrl?url={shortLink}` | Look up a short code |
| GET | `/api/{shortLink}` | Redirect to the destination |

Example creation request:

```json
{
  "originalUrl": "https://example.com/articles/a-long-page",
  "expiresAt": "2027-11-01T10:30:00+05:30"
}
```

The response contains `originalUrl`, `shortLink`, and `expiresAt`. Expiration is optional; supplied values require an ISO 8601 timezone offset. Responses use UTC. Expired redirects return `410 Gone`; unknown codes return `404 Not Found`.

## Deployment

The backend runs on OCI at `https://linkdesk-api.duckdns.org`. See the [frontend README](frontend/README.md#deployment) for GitHub Pages publishing and CORS configuration.

Database timestamps are stored as UTC. When upgrading an older database, back it up and convert timestamps from the previous server timezone to UTC before deployment.
