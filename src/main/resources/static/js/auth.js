
const API_BASE = 'http://localhost:8080';

function getToken() {
  return localStorage.getItem('token');
}


function setToken(token) {
  localStorage.setItem('token', token);
}

function clearToken() {
  localStorage.removeItem('token');
}


function isAuthenticated() {
  return !!getToken();
}


function requireAuth() {
  if (!isAuthenticated()) {
    window.location.href = '/login.html';
  }
}


function logout() {
  clearToken();
  window.location.href = '/login.html';
}


function buildHeaders(includeAuth = true) {
  const headers = { 'Content-Type': 'application/json' };
  const token = getToken();
  if (includeAuth && token) {
    headers['Authorization'] = `Bearer ${token}`;
  }
  return headers;
}


async function apiFetch(path, options = {}) {
  const url = `${API_BASE}${path}`;
  const config = {
    ...options,
    headers: {
      ...buildHeaders(),
      ...(options.headers || {}),
    },
  };

  const response = await fetch(url, config);

  if (response.status === 401) {
    clearToken();
    window.location.href = '/login.html';
    throw new Error('Unauthorized — redirecting to login');
  }

  return response;
}


async function signup(payload) {
  try {
    const res = await fetch(`${API_BASE}/users/signup`, {
      method: 'POST',
      headers: buildHeaders(false),
      body: JSON.stringify(payload),
    });
    const data = await res.json().catch(() => ({}));
    if (!res.ok) {
      return { ok: false, data: null, error: data.message || `Error ${res.status}` };
    }
    return { ok: true, data, error: null };
  } catch (err) {
    return { ok: false, data: null, error: err.message || 'Network error' };
  }
}


async function login(payload) {
  try {
    const res = await fetch(`${API_BASE}/users/login`, {
      method: 'POST',
      headers: buildHeaders(false),
      body: JSON.stringify(payload),
    });
    const data = await res.json().catch(() => ({}));
    if (!res.ok) {
      return { ok: false, token: null, error: data.message || `Error ${res.status}` };
    }
    // Accept token at root, or nested under common keys
    const token = data.token || data.jwt || data.accessToken || data.access_token;
    if (!token) {
      return { ok: false, token: null, error: 'Token not found in response' };
    }
    return { ok: true, token, error: null };
  } catch (err) {
    return { ok: false, token: null, error: err.message || 'Network error' };
  }
}
