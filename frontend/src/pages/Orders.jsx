import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { inr, orderApi } from '../api/client';
import OrderTimeline from '../components/OrderTimeline';

const fmtDate = (iso) => new Date(iso).toLocaleString('en-IN', {
  day: 'numeric', month: 'short', hour: 'numeric', minute: '2-digit',
});

export default function Orders() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [cancelling, setCancelling] = useState(null);

  const load = () => {
    setLoading(true);
    orderApi.mine().then(setOrders).catch(() => setOrders([])).finally(() => setLoading(false));
  };

  useEffect(load, []);

  const cancel = async (id) => {
    if (!window.confirm('Cancel this order?')) return;
    setCancelling(id);
    try {
      await orderApi.cancel(id);
      load();
    } catch (e) {
      alert(e.message);
    } finally {
      setCancelling(null);
    }
  };

  if (loading) return <main className="container"><p style={{ padding: 40 }}>Loading your orders…</p></main>;

  return (
    <main className="container">
      <h1 className="page-title">My orders</h1>
      <p className="page-sub">Track the feast in real time.</p>
      {orders.length === 0 ? (
        <div className="empty-cart">
          <div className="big">🧾</div>
          <h3 className="display">No orders yet</h3>
          <p>Your delicious history starts here.</p>
          <Link to="/" className="btn btn-lime" style={{ marginTop: 16 }}>Order something</Link>
        </div>
      ) : (
        orders.map((o) => (
          <div className="order-card" key={o.id}>
            <div className="order-head">
              <span className="emoji">{o.storeEmoji || '🍽️'}</span>
              <div>
                <h3>Order #{o.id} · {o.storeName}</h3>
                <div className="meta">{fmtDate(o.createdAt)} · {o.paymentMode} · {inr(o.totalAmount)}</div>
              </div>
              <span className={`status-pill status-${o.status}`}>{o.status.replace(/_/g, ' ')}</span>
            </div>
            <div className="order-body">
              <OrderTimeline status={o.status} />
              {o.items.map((it) => (
                <div className="order-line" key={it.menuItemId}>
                  <span><span className="qty">{it.quantity}×</span> {it.itemEmoji} {it.itemName}</span>
                  <b>{inr(it.lineTotal)}</b>
                </div>
              ))}
              <div className="order-line" style={{ color: 'var(--ink-soft)', fontSize: '.85rem' }}>
                <span>📍 {o.deliveryAddress}</span>
              </div>
              <div style={{ display: 'flex', gap: 10, marginTop: 12 }}>
                <Link to={`/orders/${o.id}`} className="btn btn-ghost btn-sm">Track order →</Link>
                {(o.status === 'PLACED' || o.status === 'PREPARING') && (
                  <button className="btn btn-danger btn-sm" disabled={cancelling === o.id} onClick={() => cancel(o.id)}>
                    {cancelling === o.id ? 'Cancelling…' : 'Cancel order'}
                  </button>
                )}
              </div>
            </div>
          </div>
        ))
      )}
    </main>
  );
}
