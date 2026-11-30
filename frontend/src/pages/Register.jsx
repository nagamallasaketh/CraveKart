import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Register() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ name: '', email: '', password: '', phone: '', address: '' });
  const [error, setError] = useState(null);
  const [busy, setBusy] = useState(false);

  const set = (k) => (e) => setForm((f) => ({ ...f, [k]: e.target.value }));

  const submit = async (e) => {
    e.preventDefault();
    setError(null);
    setBusy(true);
    try {
      await register({ ...form, email: form.email.trim() });
      navigate('/', { replace: true });
    } catch (err) {
      setError(err.fields ? Object.values(err.fields).join(' ') : err.message);
    } finally {
      setBusy(false);
    }
  };

  return (
    <main className="container">
      <div className="auth-wrap">
        <div className="auth-card">
          <h1>Join the feast 🎉</h1>
          <p className="sub">One account, endless cravings.</p>
          {error && <div className="form-error">{error}</div>}
          <form onSubmit={submit}>
            <div className="field">
              <label>Full name</label>
              <input className="input" required value={form.name} onChange={set('name')} placeholder="Aarav Sharma" />
            </div>
            <div className="field">
              <label>Email</label>
              <input className="input" type="email" required value={form.email} onChange={set('email')} placeholder="you@example.com" />
            </div>
            <div className="field">
              <label>Password</label>
              <input className="input" type="password" required minLength={6} value={form.password} onChange={set('password')} placeholder="Min. 6 characters" />
            </div>
            <div className="field">
              <label>Phone (optional)</label>
              <input className="input" value={form.phone} onChange={set('phone')} placeholder="+91-…" />
            </div>
            <div className="field">
              <label>Default delivery address (optional)</label>
              <textarea className="textarea" value={form.address} onChange={set('address')} placeholder="Flat, street, area, city" />
            </div>
            <button className="btn btn-lime" style={{ width: '100%' }} disabled={busy}>
              {busy ? 'Creating account…' : 'Create account'}
            </button>
          </form>
          <p className="auth-switch">Already have an account? <Link to="/login">Log in</Link></p>
        </div>
      </div>
    </main>
  );
}
