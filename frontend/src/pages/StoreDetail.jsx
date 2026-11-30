import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { inr, storeApi } from '../api/client';
import { useCart } from '../context/CartContext';
import { useAuth } from '../context/AuthContext';

const CATEGORY_LABELS = { STARTER: 'Starters', MAIN: 'Mains', DESSERT: 'Desserts', BEVERAGE: 'Sips' };

function MenuRow({ item }) {
  const { add, cart, setQty } = useCart();
  const { user } = useAuth();
  const line = cart.items.find((ci) => ci.menuItemId === item.id);

  return (
    <div className={`menu-item ${item.available ? '' : 'unavailable'}`}>
      <span className="menu-emoji">{item.imageEmoji || '🍴'}</span>
      <div className="menu-info">
        <h4>
          <span className={`veg-badge ${item.veg ? 'veg' : 'nonveg'}`} title={item.veg ? 'Veg' : 'Non-veg'} />
          {item.name}
        </h4>
        <p>{item.description}</p>
        <div className="menu-price">{inr(item.price)}</div>
      </div>
      <div className="menu-actions">
        {!item.available ? (
          <span className="soldout">Sold out</span>
        ) : !user ? (
          <Link to="/login" className="add-btn">Add +</Link>
        ) : line ? (
          <div className="stepper">
            <button onClick={() => setQty(line.id, line.quantity - 1)}>−</button>
            <span>{line.quantity}</span>
            <button onClick={() => setQty(line.id, line.quantity + 1)}>+</button>
          </div>
        ) : (
          <button className="add-btn" onClick={() => add(item.id)}>Add +</button>
        )}
      </div>
    </div>
  );
}

export default function StoreDetail() {
  const { id } = useParams();
  const [store, setStore] = useState(null);
  const [menu, setMenu] = useState({});
  const [error, setError] = useState(null);

  useEffect(() => {
    Promise.all([storeApi.get(id), storeApi.menu(id)])
      .then(([s, m]) => {
        setStore(s);
        setMenu(m);
      })
      .catch(() => setError('Kitchen not found'));
  }, [id]);

  if (error) {
    return (
      <main className="container">
        <div className="empty-cart"><div className="big">😵</div><h3 className="display">{error}</h3><Link to="/">← Back to kitchens</Link></div>
      </main>
    );
  }
  if (!store) return <main className="container"><p style={{ padding: 40 }}>Plating up…</p></main>;

  const groups = Object.entries(menu);

  return (
    <main className="container">
      <div style={{ marginTop: 24 }}>
        <Link to="/" style={{ fontWeight: 600, color: 'var(--ink-soft)' }}>← All kitchens</Link>
      </div>
      <div className="store-hero">
        <span className="big-emoji">{store.imageEmoji || '🍽️'}</span>
        <div>
          <span className="cuisine-tag" style={{ position: 'static', display: 'inline-block', marginBottom: 10 }}>{store.cuisine}</span>
          <h1>{store.name}</h1>
          <p>{store.description}</p>
          <div className="store-meta" style={{ marginTop: 12, color: '#cbbede' }}>
            <span className="rating-pill">★ {store.rating.toFixed(1)}</span>
            <span>⏱ {store.deliveryTimeMins} mins delivery</span>
          </div>
        </div>
      </div>

      {groups.map(([cat, items]) => (
        <section className="menu-section" key={cat}>
          <h2>{CATEGORY_LABELS[cat] || cat}</h2>
          <div className="menu-list">
            {items.map((item) => (
              <MenuRow key={item.id} item={item} />
            ))}
          </div>
        </section>
      ))}
    </main>
  );
}
