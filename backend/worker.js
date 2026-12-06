/**
 * CheraghV2 Backend — Cloudflare Worker
 * =====================================
 *
 * This worker is the whole backend of CheraghV2. The app is a locked-down
 * v2rayNG build: it has no manual config entry and it fetches its servers
 * from this worker as a managed subscription.
 *
 * Endpoints
 * ---------
 *  GET /cheragh/subscription   -> plain-text subscription (one ss:// link per line)
 *                                 This is the URL the app polls on launch and
 *                                 every 6 hours.
 *  GET /api/servers            -> same servers as JSON (for tooling/status)
 *  GET /                       -> small HTML status page
 *
 * How to change servers
 * ---------------------
 * Edit the SERVERS array below. For every node you need:
 *   - a display name (shown in the app server list)
 *   - a ready ss:// share link (like the ones v2rayNG exports)
 * Everything else is informational and used by /api/servers and the status page.
 *
 * Deploy
 * ------
 *  Dashboard : Workers & Pages -> Create -> Worker -> paste this file -> Deploy
 *  CLI       : npx wrangler login && npx wrangler deploy
 *
 * After deploying, set the URL below in your GitHub repo variables so CI bakes
 * it into the APK:  Settings -> Secrets and variables -> Actions -> Variables
 *   BACKEND_URL = https://<your-worker>.workers.dev/cheragh/subscription
 */

const SUBSCRIPTION_PATH = "/cheragh/subscription";

const SERVERS = [
  {
    name: "Germany-Frankfurt-1",
    server: "63.177.253.242",
    server_port: 443,
    method: "2022-blake3-chacha20-poly1305",
    password: "8yO3ANWefuuGs1lRKXECQA1FEhxlWFV2ppQMcBaZo5Y=",
    uri: "ss://MjAyMi1ibGFrZTMtY2hhY2hhMjAtcG9seTEzMDU6OHlPM0FOV2VmdXVHczFsUktYRUNRQTFGRWh4bFdGVjJwcFFNY0JhWm81WT0@63.177.253.242:443#Germany-Frankfurt-1",
    location: { country: "Germany", city: "Frankfurt", country_code: "DE" }
  },
  {
    name: "Germany-Frankfurt-2",
    server: "34.244.28.181",
    server_port: 443,
    method: "2022-blake3-chacha20-poly1305",
    password: "0F8GhH/jD27Oi+faV0xw4cNcv7VVSaXr5ZWdUxEePhE=",
    uri: "ss://MjAyMi1ibGFrZTMtY2hhY2hhMjAtcG9seTEzMDU6MEY4R2hIL2pEMjdPaStmYVYweHc0Y05jdjdWVlNhWHI1WldkVXhFZVBoRT0@34.244.28.181:443#Germany-Frankfurt-2",
    location: { country: "Germany", city: "Frankfurt", country_code: "DE" }
  },
  {
    name: "London-UK",
    server: "18.171.136.49",
    server_port: 443,
    method: "2022-blake3-chacha20-poly1305",
    password: "Cg2Dw4OhdBZhqbeO9ZTA3g/Gk/AvsrYZGhAJeGnQIx4=",
    uri: "ss://MjAyMi1ibGFrZTMtY2hhY2hhMjAtcG9seTEzMDU6Q2cyRHc0T2hkQlpocWJlTzlaVEEzZy9Hay9BdnNyWVpHaEFKZUduUUl4ND0@18.171.136.49:443#London-UK",
    location: { country: "United Kingdom", city: "London", country_code: "GB" }
  }
];

const CORS = {
  "Access-Control-Allow-Origin": "*",
  "Access-Control-Allow-Methods": "GET, OPTIONS",
  "Access-Control-Allow-Headers": "*"
};

function subscriptionText() {
  return SERVERS.map(s => s.uri).join("\n") + "\n";
}

function statusHtml(url) {
  const rows = SERVERS.map(s => `
      <tr>
        <td>${s.name}</td>
        <td>${s.server}:${s.server_port}</td>
        <td>${s.method}</td>
        <td>${s.location.city}, ${s.location.country}</td>
      </tr>`).join("");
  return `<!DOCTYPE html>
<html lang="fa" dir="rtl">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>CheraghV2 Backend</title>
  <style>
    body { background:#0d1220; color:#e7ecf7; font-family:system-ui,sans-serif; margin:0; padding:40px 20px; }
    .card { max-width:760px; margin:0 auto; background:#161d31; border:1px solid #26304d; border-radius:16px; padding:28px; }
    h1 { margin:0 0 6px; font-size:26px; }
    p { color:#9fb0d0; margin:4px 0 18px; }
    code { background:#0d1220; padding:3px 8px; border-radius:6px; font-size:13px; color:#7fd4a8; word-break:break-all; }
    table { width:100%; border-collapse:collapse; font-size:14px; }
    th, td { text-align:right; padding:9px 10px; border-bottom:1px solid #26304d; }
    th { color:#9fb0d0; font-weight:600; }
    .ok { color:#7fd4a8; font-weight:600; }
  </style>
</head>
<body>
  <div class="card">
    <h1>چراغ — CheraghV2 Backend</h1>
    <p>بک‌اند مدیریت سرورها فعال است و <span class="ok">${SERVERS.length} سرور</span> سرو می‌دهد.</p>
    <p>آدرس اشتراک اپلیکیشن: <code>${url.origin}${SUBSCRIPTION_PATH}</code></p>
    <table>
      <tr><th>نام</th><th>آدرس</th><th>پروتکل</th><th>موقعیت</th></tr>
      ${rows}
    </table>
  </div>
</body>
</html>`;
}

export default {
  async fetch(request) {
    const url = new URL(request.url);

    if (request.method === "OPTIONS") {
      return new Response(null, { status: 204, headers: CORS });
    }
    if (request.method !== "GET") {
      return new Response("Method not allowed", { status: 405, headers: CORS });
    }

    switch (url.pathname) {
      case SUBSCRIPTION_PATH:
        return new Response(subscriptionText(), {
          status: 200,
          headers: {
            ...CORS,
            "Content-Type": "text/plain; charset=utf-8",
            "Cache-Control": "no-store",
            "profile-update-interval": "6"
          }
        });

      case "/api/servers":
        return new Response(JSON.stringify({
          app: "CheraghV2",
          updated_at: new Date().toISOString(),
          count: SERVERS.length,
          subscription_url: url.origin + SUBSCRIPTION_PATH,
          servers: SERVERS.map(({ uri, name, server, server_port, method, password, location }) => ({
            name, server, server_port, method, password, location, uri
          }))
        }, null, 2), {
          status: 200,
          headers: { ...CORS, "Content-Type": "application/json; charset=utf-8" }
        });

      case "/":
        return new Response(statusHtml(url), {
          status: 200,
          headers: { ...CORS, "Content-Type": "text/html; charset=utf-8" }
        });

      default:
        return new Response("Not found", { status: 404, headers: CORS });
    }
  }
};
