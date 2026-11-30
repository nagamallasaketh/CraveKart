import { createContext, useContext, useEffect, useState } from 'react';
import { authApi } from '../api/client';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = localStorage.getItem('cravekart_token');
    if (!token) {
      setLoading(false);
      return;
    }
    authApi
      .me()
      .then((res) => setUser({ id: res.id, name: res.name, email: res.email, role: res.role }))
      .catch(() => localStorage.removeItem('cravekart_token'))
      .finally(() => setLoading(false));
  }, []);

  const saveSession = (res) => {
    localStorage.setItem('cravekart_token', res.token);
    setUser({ id: res.id, name: res.name, email: res.email, role: res.role });
  };

  const login = async (email, password) => {
    const res = await authApi.login({ email, password });
    saveSession(res);
    return res;
  };

  const register = async (payload) => {
    const res = await authApi.register(payload);
    saveSession(res);
    return res;
  };

  const logout = () => {
    localStorage.removeItem('cravekart_token');
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, loading, login, register, logout, isAdmin: user?.role === 'ADMIN' }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
