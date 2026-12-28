/**
 * api.js
 * Handles credential storage (Basic Auth) and a thin fetch wrapper.
 *
 * NOTE: The backend uses HTTP Basic auth (httpBasic() in SecurityConfig) and
 * has no /me or /whoami endpoint, so it cannot tell the frontend which role a
 * logged-in user actually has. The login screen asks the person to pick their
 * role explicitly; that choice only controls which action cards are SHOWN.
 * Real authorization is still enforced server-side on every request via
 * hasRole/hasAnyRole, so picking the "wrong" role here just means you'll see
 * buttons that come back 403 — nothing insecure about it.
 */

const AUTH_STORAGE_KEY = 'sm_auth';

const Auth = {
  save({ username, password, role }) {
    const token = btoa(`${username}:${password}`);
    sessionStorage.setItem(AUTH_STORAGE_KEY, JSON.stringify({ username, token, role }));
  },

  get() {
    const raw = sessionStorage.getItem(AUTH_STORAGE_KEY);
    return raw ? JSON.parse(raw) : null;
  },

  clear() {
    sessionStorage.removeItem(AUTH_STORAGE_KEY);
  },

  requireLogin() {
    const session = Auth.get();
    if (!session) {
      window.location.href = 'index.html';
      return null;
    }
    return session;
  }
};

/**
 * Calls the API with the stored Basic Auth header.
 * Returns { ok, status, data } — data is parsed JSON when possible,
 * otherwise the raw response text.
 */
async function callApi(method, path, body) {
  const session = Auth.get();
  if (!session) throw new Error('Not logged in');

  const headers = {
    Authorization: `Basic ${session.token}`
  };
  if (body !== undefined) headers['Content-Type'] = 'application/json';

  const res = await fetch(path, {
    method,
    headers,
    body: body !== undefined ? JSON.stringify(body) : undefined
  });

  const text = await res.text();
  let data;
  try {
    data = text ? JSON.parse(text) : null;
  } catch {
    data = text;
  }

  return { ok: res.ok, status: res.status, data };
}
