import { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { inr, orderApi } from '../api/client';
import { useCart } from '../context/CartContext';
import { useAuth } from '../context/AuthContext';

const PAY_MODES = [
  { key: 'UPI', icon: '📱', title: 'UPI', sub: 'GPay, PhonePe, Paytm — instant' },
  { key: 'CARD', icon: '💳', title: 'Card', sub: 'Credit / debit card' },
  { key: 'COD', icon: '💵', title: 'Cash on delivery', sub: 'Pay the rider at your door' },
];

export default function Checkout() {
  const { cart, refresh } = useCart();
  const { user } = useAuth();
  const navigate = useNavigate();
  const [address, setAddress] = useState('');
  const [payMode, setPayMode] = useState('UPI');
  const [error, setError] = useState(null);
  const [busy, setBusy] = useState(false);

  useEffect(() => {
    if (user?.address) setAddress(user.address);
  }, [user]);

  const placeOrder = async () => {
    setError(null);
    if (!address.trim()) {
      setError('Please enter a delivery address.');
      return;
    }
    setBusy(true);
    try {
      const order = await orderApi.checkout({ deliveryAddress: address.trim(), paymentMode: payMode });
      await refresh();
      navigate(`/orders/${order.id}`, { replace: true });
    } catch (e) {
      setError(e.message);
    } finally {
      setBusy(false);
    }
  };

  if (cart.items.length === 0) {
    return (
      <main className="container">
        <div className="empty-cart">
          <div className="big">🛒</div>
          <h3 className="display">Nothing to check out</h3>
          <p>Your kart is empty.</p>
          <Link to="/" className="btn btn-lime" style={{ marginTop: 16 }}>Browse kitchens</Link>
        </div>
      </main>
    );
  }

  return (
    <main className="container">
      <h1 className="page-title">Checkout</h1>
      <p className="page-sub">Almost there — just the boring bits.</p>
      <div className="checkout-grid">
        <div>
          <div className="panel" style={{ marginBottom: 22 }}>
            <h2>📍 Delivery address</h2>
            <div className="field">
              <textarea
                className="textarea"
                value={address}
                onChange={(e) => setAddress(e.target.value)}
                placeholder="Flat 4B, Street 12, Kothapet, Hyderabad — 500035"
              />
            </div>
          </div>
          <div className="panel">
            <h2>💸 Payment</h2>
            <div className="pay-options">
              {PAY_MODES.map((p) => (
                <div
                  key={p.key}
                  className={`pay-option ${payMode === p.key ? 'selected' : ''}`}
                  onClick={() => setPayMode(p.key)}
                >
                  <span className="radio" />
                  <span style={{ fontSize: '1.6rem' }}>{p.icon}</span>
                  <span><b>{p.title}</b><small>{p.sub}</small></span>
                </div>
              ))}
            </div>
            <div className="mock-note">
              🧪 Demo mode: no real money moves. The chosen mode is just recorded on the order,
              like a payment gateway would confirm it.
            </div>
          </div>
        </div>
        <div>
          <div className="panel">
            <h2>🧾 Order summary</h2>
            {cart.items.map((ci) => (
              <div className="order-line" key={ci.id}>
                <span><span className="qty">{ci.quantity}×</span> {ci.itemName}</span>
                <b>{inr(ci.lineTotal)}</b>
              </div>
            ))}
            <div style={{ marginTop: 12 }}>
              <div className="totals-row"><span>Subtotal</span><span>{inr(cart.subtotal)}</span></div>
              <div className="totals-row"><span>Delivery fee</span><span>{inr(cart.deliveryFee)}</span></div>
              <div className="totals-row grand"><span>To pay</span><span>{inr(cart.total)}</span></div>
            </div>
            {error && <div className="form-error" style={{ marginTop: 14 }}>{error}</div>}
            <button className="btn btn-lime" style={{ width: '100%', marginTop: 16 }} onClick={placeOrder} disabled={busy}>
              {busy ? 'Placing order…' : `Place order · ${inr(cart.total)}`}
            </button>
          </div>
        </div>
      </div>
    </main>
  );
}
