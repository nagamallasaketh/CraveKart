import { useNavigate } from 'react-router-dom';
import { useCart } from '../context/CartContext';
import { inr } from '../api/client';

export default function CartDrawer() {
  const { cart, open, setOpen, setQty, removeItem, notice } = useCart();
  const navigate = useNavigate();

  if (!open) return null;

  const goCheckout = () => {
    setOpen(false);
    navigate('/checkout');
  };

  return (
    <>
      <div className="drawer-overlay" onClick={() => setOpen(false)} />
      <aside className="cart-drawer">
        <div className="drawer-head">
          <h3>🛒 Your Kart {cart.itemCount > 0 && `(${cart.itemCount})`}</h3>
          <button className="drawer-close" onClick={() => setOpen(false)}>✕</button>
        </div>
        <div className="drawer-body">
          {notice && <div className="form-error">{notice}</div>}
          {cart.items.length === 0 ? (
            <div className="empty-cart">
              <div className="big">🍽️</div>
              <h3 className="display">Kart's empty</h3>
              <p>Cravings won't satisfy themselves. Go grab something tasty.</p>
            </div>
          ) : (
            cart.items.map((ci) => (
              <div className="cart-line" key={ci.id}>
                <span className="emoji">{ci.itemEmoji || '🍴'}</span>
                <div className="info">
                  <b>{ci.itemName}</b>
                  <div className="price">{inr(ci.unitPrice)} each</div>
                </div>
                <div className="stepper">
                  <button onClick={() => setQty(ci.id, ci.quantity - 1)}>−</button>
                  <span>{ci.quantity}</span>
                  <button onClick={() => setQty(ci.id, ci.quantity + 1)}>+</button>
                </div>
                <div style={{ fontWeight: 700 }}>{inr(ci.lineTotal)}</div>
                <button className="link-btn" style={{ color: '#a33' }} onClick={() => removeItem(ci.id)}>✕</button>
              </div>
            ))
          )}
        </div>
        {cart.items.length > 0 && (
          <div className="drawer-foot">
            <div className="totals-row"><span>Subtotal</span><span>{inr(cart.subtotal)}</span></div>
            <div className="totals-row"><span>Delivery fee</span><span>{inr(cart.deliveryFee)}</span></div>
            <div className="totals-row grand"><span>To pay</span><span>{inr(cart.total)}</span></div>
            <button className="btn btn-lime" style={{ width: '100%', marginTop: 14 }} onClick={goCheckout}>
              Checkout →
            </button>
          </div>
        )}
      </aside>
    </>
  );
}
