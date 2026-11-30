import { useEffect, useState } from 'react';
import { storeApi } from '../api/client';
import StoreCard from '../components/StoreCard';

const TICKER = 'FREE DELIVERY OVER ₹499 ✦ 4 KILLER KITCHENS ✦ 30-MIN AVG DELIVERY ✦ UPI · CARD · COD ✦ ';

export default function Home() {
  const [stores, setStores] = useState([]);
  const [cuisines, setCuisines] = useState([]);
  const [search, setSearch] = useState('');
  const [cuisine, setCuisine] = useState('');
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    storeApi.cuisines().then(setCuisines).catch(() => {});
  }, []);

  useEffect(() => {
    setLoading(true);
    const t = setTimeout(() => {
      const params = {};
      if (search.trim()) params.search = search.trim();
      if (cuisine) params.cuisine = cuisine;
      storeApi
        .list(params)
        .then(setStores)
        .catch(() => setStores([]))
        .finally(() => setLoading(false));
    }, 250);
    return () => clearTimeout(t);
  }, [search, cuisine]);

  return (
    <>
      <header className="hero">
        <div className="hero-inner">
          <span className="hero-kicker">Food delivery, but make it fun</span>
          <h1>
            Crave it. <span className="lime">Kart it.</span> Get it hot.
          </h1>
          <p>
            Four hand-picked kitchens, zero boring menus. Biryani at midnight, pizza on a
            Tuesday, dessert just because — CraveKart gets it to your door.
          </p>
          <div className="hero-cta">
            <a href="#stores" className="btn btn-lime">Browse kitchens 🍽️</a>
            <a href="#stores" className="btn" style={{ background: 'transparent', color: '#FAF5EC', borderColor: '#FAF5EC' }}>
              How it works
            </a>
          </div>
        </div>
        <div className="hero-emoji">🛵</div>
      </header>

      <div className="marquee">
        <span>{TICKER.repeat(4)}</span>
      </div>

      <main className="container" id="stores">
        <div className="section-head">
          <h2>Kitchens near you</h2>
          <span className="count">{stores.length} open</span>
        </div>

        <div className="filters">
          <div className="search-box">
            <span className="icon">🔍</span>
            <input
              className="input"
              placeholder="Search biryani, pizza, dosa…"
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>
          <button className={`chip ${cuisine === '' ? 'active' : ''}`} onClick={() => setCuisine('')}>
            All
          </button>
          {cuisines.map((c) => (
            <button
              key={c}
              className={`chip ${cuisine === c ? 'active' : ''}`}
              onClick={() => setCuisine(cuisine === c ? '' : c)}
            >
              {c}
            </button>
          ))}
        </div>

        {loading ? (
          <p style={{ padding: '40px 0', color: 'var(--ink-soft)' }}>Firing up the kitchens…</p>
        ) : stores.length === 0 ? (
          <div className="empty-cart">
            <div className="big">🔍</div>
            <h3 className="display">No kitchens matched</h3>
            <p>Try a different craving.</p>
          </div>
        ) : (
          <div className="store-grid">
            {stores.map((s, i) => (
              <StoreCard key={s.id} store={s} index={i} />
            ))}
          </div>
        )}
      </main>
    </>
  );
}
