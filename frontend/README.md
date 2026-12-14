# URL Shortner UI

Static HTML, CSS, and JavaScript frontend. No build step or package manager is required.

## Run locally

From this directory:

```powershell
python -m http.server 5500
```

Open `http://localhost:5500`. Set `apiBaseUrl` in [config.js](config.js) to your backend origin, without `/api`. The default is `https://linkdesk-api.duckdns.org`.

The backend must allow the frontend's exact origin through `FRONTEND_ORIGIN`. Expiration times are entered and displayed locally and sent to the API in UTC.

## Deployment

1. In GitHub **Settings > Pages**, select **GitHub Actions** as the source.
2. Push frontend changes to `main`. The [Pages workflow](../.github/workflows/pages.yml) publishes this directory; it can also be run manually.
3. On the backend, set `FRONTEND_ORIGIN=https://anmol-agrawal-codes.github.io` and restart the service. Do not include `/URLShortner/` or a trailing slash.

Expected site: `https://anmol-agrawal-codes.github.io/URLShortner/`.

The workflow uploads a uniquely named artifact per attempt, then deploys it in a dependent job.

The API must use HTTPS. The backend allows one frontend origin, so switching to GitHub Pages replaces localhost access.
