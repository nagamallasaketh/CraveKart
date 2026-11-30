import { useEffect, useState } from 'react';
import { adminApi, inr, storeApi } from '../api/client';

const CATEGORIES = ['STARTER', 'MAIN', 'DESSERT', 'BEVERAGE'];
const STATUSES = ['PLACED', 'PREPARING', 'ON_THE_WAY', 'DELIVERED', 'CANCELLED'];
const fmtDate = (iso) => new Date(iso).toLocaleString('en-IN', { day: 'numeric', month: 'short', hour: 'numeric', minute: '2-digit' });

const emptyStore = { name: '', cuisine: '', description: '', rating: 4.0, deliveryTimeMins: 30, imageEmoji: '🍽️' };
const emptyItem = { name: '', description: '', price: 99, category: 'MAIN', veg: true, available: true, imageEmoji: '🍴' };

function StoresTab() {
  const [stores, setStores] = useState([]);
  const [form, setForm] = useState(emptyStore);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState(null);

  const load = () => storeApi.list().then(setStores).catch(() => {});
  useEffect(load, []);

  const set = (k) => (e) => setForm((f) => ({ ...f, [k]: e.target.type === 'checkbox' ? e.target.checked : e.target.value }));

  const submit = async (e) => {
    e.preventDefault();
    setError(null);
    try {
      const payload = { ...form, rating: Number(form.rating), deliveryTimeMins: Number(form.deliveryTimeMins) };
      if (editing) await adminApi.updateStore(editing, payload);
      else await adminApi.createStore(payload);
      setForm(emptyStore);
      setEditing(null);
      load();
    } catch (err) { setError(err.message); }
  };

  const startEdit = (s) => { setEditing(s.id); setForm({ name: s.name, cuisine: s.cuisine, description: s.description || '', rating: s.rating, deliveryTimeMins: s.deliveryTimeMins, imageEmoji: s.imageEmoji || '' }); window.scrollTo({ top: 0, behavior: 'smooth' }); };
  const remove = async (id) => { if (!window.confirm('Delete this store and its whole menu?')) return; await adminApi.deleteStore(id); load(); };

  return (
    <>
      <div className="panel" style={{ marginBottom: 22 }}>
        <h2>{editing ? `✏️ Edit store #${editing}` : '➕ New store'}</h2>
        {error && <div className="form-error">{error}</div>}
        <form onSubmit={submit}>
          <div className="inline-form">
            <input className="input" placeholder="Store name *" required value={form.name} onChange={set('name')} />
            <input className="input" placeholder="Cuisine *" required value={form.cuisine} onChange={set('cuisine')} />
            <input className="input" placeholder="Emoji (🍕)" value={form.imageEmoji} onChange={set('imageEmoji')} />
            <input className="input" type="number" step="0.1" min="0" max="5" placeholder="Rating" value={form.rating} onChange={set('rating')} />
            <input className="input" type="number" min="1" placeholder="Delivery mins" value={form.deliveryTimeMins} onChange={set('deliveryTimeMins')} />
          </div>
          <div className="field"><textarea className="textarea" placeholder="Description" value={form.description} onChange={set('description')} /></div>
          <div style={{ display: 'flex', gap: 10 }}>
            <button className="btn btn-lime btn-sm" type="submit">{editing ? 'Save changes' : 'Add store'}</button>
            {editing && <button className="btn btn-ghost btn-sm" type="button" onClick={() => { setEditing(null); setForm(emptyStore); }}>Cancel</button>}
          </div>
        </form>
      </div>
      <div className="panel">
        <h2>🏪 Stores ({stores.length})</h2>
        <div style={{ overflowX: 'auto' }}>
          <table className="admin-table">
            <thead><tr><th>#</th><th>Store</th><th>Cuisine</th><th>Rating</th><th>Delivery</th><th></th></tr></thead>
            <tbody>
              {stores.map((s) => (
                <tr key={s.id}>
                  <td>{s.id}</td>
                  <td><b>{s.imageEmoji} {s.name}</b></td>
                  <td>{s.cuisine}</td>
                  <td>★ {s.rating.toFixed(1)}</td>
                  <td>{s.deliveryTimeMins} min</td>
                  <td style={{ whiteSpace: 'nowrap' }}>
                    <button className="btn btn-plum btn-sm" onClick={() => startEdit(s)}>Edit</button>{' '}
                    <button className="btn btn-danger btn-sm" onClick={() => remove(s.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </>
  );
}

function MenuTab() {
  const [stores, setStores] = useState([]);
  const [storeId, setStoreId] = useState('');
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(emptyItem);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => { storeApi.list().then((s) => { setStores(s); if (s.length) setStoreId(String(s[0].id)); }).catch(() => {}); }, []);
  useEffect(() => { if (storeId) storeApi.menu(storeId).then((m) => setItems(Object.values(m).flat())).catch(() => setItems([])); }, [storeId]);

  const set = (k) => (e) => setForm((f) => ({ ...f, [k]: e.target.type === 'checkbox' ? e.target.checked : e.target.value }));

  const submit = async (e) => {
    e.preventDefault();
    setError(null);
    try {
      const payload = { ...form, price: Number(form.price) };
      if (editing) await adminApi.updateMenuItem(storeId, editing, payload);
      else await adminApi.createMenuItem(storeId, payload);
      setForm(emptyItem);
      setEditing(null);
      storeApi.menu(storeId).then((m) => setItems(Object.values(m).flat()));
    } catch (err) { setError(err.message); }
  };

  const startEdit = (it) => { setEditing(it.id); setForm({ name: it.name, description: it.description || '', price: it.price, category: it.category, veg: it.veg, available: it.available, imageEmoji: it.imageEmoji || '' }); };
  const remove = async (id) => { if (!window.confirm('Delete this menu item?')) return; await adminApi.deleteMenuItem(storeId, id); setItems(items.filter((i) => i.id !== id)); };

  return (
    <>
      <div className="panel" style={{ marginBottom: 22 }}>
        <h2>🍴 Menu items</h2>
        <div className="field" style={{ maxWidth: 320 }}>
          <label>Store</label>
          <select className="select" value={storeId} onChange={(e) => setStoreId(e.target.value)}>
            {stores.map((s) => <option key={s.id} value={s.id}>{s.name}</option>)}
          </select>
        </div>
        {error && <div className="form-error">{error}</div>}
        <form onSubmit={submit}>
          <div className="inline-form">
            <input className="input" placeholder="Item name *" required value={form.name} onChange={set('name')} />
            <input className="input" type="number" min="1" placeholder="Price ₹ *" required value={form.price} onChange={set('price')} />
            <select className="select" value={form.category} onChange={set('category')}>
              {CATEGORIES.map((c) => <option key={c} value={c}>{c}</option>)}
            </select>
            <input className="input" placeholder="Emoji (🍔)" value={form.imageEmoji} onChange={set('imageEmoji')} />
          </div>
          <div className="field"><textarea className="textarea" placeholder="Description" value={form.description} onChange={set('description')} /></div>
          <div style={{ display: 'flex', gap: 18, marginBottom: 14, fontWeight: 600, fontSize: '.9rem' }}>
            <label><input type="checkbox" checked={form.veg} onChange={set('veg')} /> Veg</label>
            <label><input type="checkbox" checked={form.available} onChange={set('available')} /> Available</label>
          </div>
          <div style={{ display: 'flex', gap: 10 }}>
            <button className="btn btn-lime btn-sm" type="submit">{editing ? 'Save changes' : 'Add item'}</button>
            {editing && <button className="btn btn-ghost btn-sm" type="button" onClick={() => { setEditing(null); setForm(emptyItem); }}>Cancel</button>}
          </div>
        </form>
      </div>
      <div className="panel">
        <h2>📋 {items.length} items</h2>
        <div style={{ overflowX: 'auto' }}>
          <table className="admin-table">
            <thead><tr><th>Item</th><th>Category</th><th>Price</th><th>Veg</th><th>Live</th><th></th></tr></thead>
            <tbody>
              {items.map((it) => (
                <tr key={it.id}>
                  <td><b>{it.imageEmoji} {it.name}</b></td>
                  <td>{it.category}</td>
                  <td>{inr(it.price)}</td>
                  <td>{it.veg ? '🟢' : '🔴'}</td>
                  <td>{it.available ? '✅' : '❌'}</td>
                  <td style={{ whiteSpace: 'nowrap' }}>
                    <button className="btn btn-plum btn-sm" onClick={() => startEdit(it)}>Edit</button>{' '}
                    <button className="btn btn-danger btn-sm" onClick={() => remove(it.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </>
  );
}

function OrdersTab() {
  const [orders, setOrders] = useState([]);
  const [error, setError] = useState(null);

  const load = () => adminApi.orders().then(setOrders).catch((e) => setError(e.message));
  useEffect(load, []);

  const changeStatus = async (id, status) => {
    setError(null);
    try {
      const updated = await adminApi.setStatus(id, status);
      setOrders((os) => os.map((o) => (o.id === id ? updated : o)));
    } catch (e) {
      setError(e.message);
    }
  };

  return (
    <div className="panel">
      <h2>🧾 All orders ({orders.length})</h2>
      {error && <div className="form-error">{error}</div>}
      <div style={{ overflowX: 'auto' }}>
        <table className="admin-table">
          <thead><tr><th>#</th><th>Customer</th><th>Store</th><th>Items</th><th>Total</th><th>Pay</th><th>Placed</th><th>Status</th></tr></thead>
          <tbody>
            {orders.map((o) => (
              <tr key={o.id}>
                <td><b>#{o.id}</b></td>
                <td>{o.customerName}</td>
                <td>{o.storeEmoji} {o.storeName}</td>
                <td>{o.items.map((it) => `${it.quantity}× ${it.itemName}`).join(', ')}</td>
                <td><b>{inr(o.totalAmount)}</b></td>
                <td>{o.paymentMode}</td>
                <td style={{ whiteSpace: 'nowrap' }}>{fmtDate(o.createdAt)}</td>
                <td>
                  <select
                    className="select"
                    style={{ width: 'auto', padding: '6px 10px' }}
                    value={o.status}
                    onChange={(e) => changeStatus(o.id, e.target.value)}
                  >
                    {STATUSES.map((s) => <option key={s} value={s}>{s.replace(/_/g, ' ')}</option>)}
                  </select>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
      <p className="mock-note">Invalid jumps (e.g. PLACED → DELIVERED) are rejected by the backend with a 400.</p>
    </div>
  );
}

export default function Admin() {
  const [tab, setTab] = useState('orders');
  return (
    <main className="container">
      <h1 className="page-title">Admin console 🛠️</h1>
      <p className="page-sub">Kitchens, menus and the full order firehose.</p>
      <div className="admin-tabs">
        <button className={`chip ${tab === 'orders' ? 'active' : ''}`} onClick={() => setTab('orders')}>🧾 Orders</button>
        <button className={`chip ${tab === 'stores' ? 'active' : ''}`} onClick={() => setTab('stores')}>🏪 Stores</button>
        <button className={`chip ${tab === 'menu' ? 'active' : ''}`} onClick={() => setTab('menu')}>🍴 Menu items</button>
      </div>
      {tab === 'orders' && <OrdersTab />}
      {tab === 'stores' && <StoresTab />}
      {tab === 'menu' && <MenuTab />}
      <div style={{ height: 40 }} />
    </main>
  );
}
