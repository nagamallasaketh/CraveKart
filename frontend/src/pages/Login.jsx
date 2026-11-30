import { useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Login() {
  const { login } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState(null);
  const [busy, setBusy] = useState(false);

  const submit = async (e) => {
    e.preventDefault();
    setError(null);
    setBusy(true);
    try {
      const res = await login(email.trim(), password);
      navigate(res.role === 'ADMIN' ? '/admin' : location.state?.from || '/', { replace: true });
    } catch (err) {
      setError(err.status === 401 || err.status === 403 ? 'Wrong email or password. Try again.' : err.message);
    } finally {
      setBusy(false);
    }
  };

  return (
    <main className="container">
      <div className="auth-wrap">
        <div className="auth-card">
          <h1>Welcome back 👋</h1>
          <p className="sub">Log in to keep the cravings coming.</p>
          {error && <div className="form-error">{error}</div>}
          <form onSubmit={submit}>
            <div className="field">
              <label>Email</label>
              <input className="input" type="email" required value={email} onChange={(e) => setEmail(e.target.value)} placeholder="you@example.com" />
            </div>
            <div className="field">
              <label>Password</label>
              <input className="input" type="password" required value={password} onChange={(e) => setPassword(e.target.value)} placeholder="••••••••" />
            </div>
            <button className="btn btn-plum" style={{ width: '100%' }} disabled={busy}>
              {busy ? 'Logging in…' : 'Login'}
            </button>
          </form>
          <p className="auth-switch">New to CraveKart? <Link to="/register">Create an account</Link></p>
          <div className="demo-creds">
            <b style={{ color: 'var(--lime-400)' }}>Demo logins</b><br />
            Customer: <code>customer1@demo.com</code> / <code>cust123</code><br />
            Admin: <code>admin@demo.com</code> / <code>admin123</code>
          </div>
        </div>
      </div>
    </main>
  );
}
