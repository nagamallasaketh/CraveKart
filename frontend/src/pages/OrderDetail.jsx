import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { inr, orderApi } from '../api/client';
import OrderTimeline from '../components/OrderTimeline';

const fmtDate = (iso) => new Date(iso).toLocaleString('en-IN', {
  day: 'numeric', month: 'short', hour: 'numeric', minute: '2-digit',
});

export default function OrderDetail() {
  const { id } = useParams();
  const [order, setOrder] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => {
    let alive = true;
    const load = () => orderApi.get(id).then((o) => alive && setOrder(o)).catch((e) => alive && setError(e.message));
    load();
    const t = setInterval(load, 8000); // live status refresh
    return () => { alive = false; clearInterval(t); };
  }, [id]);

  if (error) {
    return (
      <main className="container">
        <div className="empty-cart"><div className="big">😵</div><h3 className="display">{error}</h3><Link to="/orders">← My orders</Link></div>
      </main>
    );
  }
  if (!order) return <main className="container"><p style={{ padding: 40 }}>Tracking your order…</p></main>;

  return (
    <main className="container">
      <div style={{ marginTop: 24 }}>
        <Link to="/orders" style={{ fontWeight: 600, color: 'var(--ink-soft)' }}>← My orders</Link>
      </div>
      <div className="order-card" style={{ marginTop: 18 }}>
        <div className="order-head">
          <span className="emoji" style={{ fontSize: '2.6rem' }}>{order.storeEmoji || '🍽️'}</span>
          <div>
            <h3 style={{ fontSize: '1.4rem' }}>Order #{order.id} · {order.storeName}</h3>
            <div className="meta">{fmtDate(order.createdAt)} · Paid via {order.paymentMode}</div>
          </div>
          <span className={`status-pill status-${order.status}`}>{order.status.replace(/_/g, ' ')}</span>
        </div>
        <div className="order-body">
          <OrderTimeline status={order.status} />
          <div className="panel" style={{ boxShadow: 'none', marginTop: 10 }}>
            {order.items.map((it) => (
              <div className="order-line" key={it.menuItemId}>
                <span><span className="qty">{it.quantity}×</span> {it.itemEmoji} {it.itemName}</span>
                <b>{inr(it.lineTotal)}</b>
              </div>
            ))}
            <div className="totals-row grand"><span>Total</span><span>{inr(order.totalAmount)}</span></div>
            <div className="order-line" style={{ color: 'var(--ink-soft)', fontSize: '.85rem', marginTop: 8 }}>
              <span>📍 Delivering to: {order.deliveryAddress}</span>
            </div>
          </div>
          <p style={{ fontSize: '.82rem', color: 'var(--ink-soft)', marginTop: 10 }}>
            Status refreshes automatically every few seconds.
          </p>
        </div>
      </div>
    </main>
  );
}
