// Tiny fetch wrapper: attaches the JWT, unwraps JSON, throws Error with the
// server's message on non-2xx so UI can show it directly.

const BASE = import.meta.env.VITE_API_URL || '';

export function getToken() {
  return localStorage.getItem('cravekart_token');
}

export async function api(path, { method = 'GET', body, auth = true } = {}) {
  const headers = { 'Content-Type': 'application/json' };
  const token = getToken();
  if (auth && token) headers['Authorization'] = `Bearer ${token}`;

  const res = await fetch(`${BASE}${path}`, {
    method,
    headers,
    body: body !== undefined ? JSON.stringify(body) : undefined,
  });

  const text = await res.text();
  const data = text ? JSON.parse(text) : null;

  if (!res.ok) {
    const message = (data && (data.message || data.error)) || `Request failed (${res.status})`;
    const err = new Error(message);
    err.status = res.status;
    err.fields = data && data.fieldErrors;
    throw err;
  }
  return data;
}

export const authApi = {
  register: (payload) => api('/api/auth/register', { method: 'POST', body: payload, auth: false }),
  login: (payload) => api('/api/auth/login', { method: 'POST', body: payload, auth: false }),
  me: () => api('/api/auth/me'),
};

export const storeApi = {
  list: (params = {}) => {
    const q = new URLSearchParams(params).toString();
    return api(`/api/stores${q ? `?${q}` : ''}`, { auth: false });
  },
  cuisines: () => api('/api/stores/cuisines', { auth: false }),
  get: (id) => api(`/api/stores/${id}`, { auth: false }),
  menu: (id) => api(`/api/stores/${id}/menu`, { auth: false }),
};

export const cartApi = {
  get: () => api('/api/cart'),
  add: (menuItemId, quantity = 1) => api('/api/cart/items', { method: 'POST', body: { menuItemId, quantity } }),
  update: (id, quantity) => api(`/api/cart/items/${id}`, { method: 'PUT', body: { quantity } }),
  remove: (id) => api(`/api/cart/items/${id}`, { method: 'DELETE' }),
  clear: () => api('/api/cart', { method: 'DELETE' }),
};

export const orderApi = {
  checkout: (payload) => api('/api/orders/checkout', { method: 'POST', body: payload }),
  mine: () => api('/api/orders'),
  get: (id) => api(`/api/orders/${id}`),
  cancel: (id) => api(`/api/orders/${id}/cancel`, { method: 'POST' }),
};

export const adminApi = {
  createStore: (p) => api('/api/admin/stores', { method: 'POST', body: p }),
  updateStore: (id, p) => api(`/api/admin/stores/${id}`, { method: 'PUT', body: p }),
  deleteStore: (id) => api(`/api/admin/stores/${id}`, { method: 'DELETE' }),
  createMenuItem: (storeId, p) => api(`/api/admin/stores/${storeId}/menu-items`, { method: 'POST', body: p }),
  updateMenuItem: (storeId, itemId, p) => api(`/api/admin/stores/${storeId}/menu-items/${itemId}`, { method: 'PUT', body: p }),
  deleteMenuItem: (storeId, itemId) => api(`/api/admin/stores/${storeId}/menu-items/${itemId}`, { method: 'DELETE' }),
  orders: () => api('/api/admin/orders'),
  setStatus: (id, status) => api(`/api/admin/orders/${id}/status`, { method: 'PATCH', body: { status } }),
};

export const inr = (n) => `₹${Number(n).toLocaleString('en-IN')}`;
