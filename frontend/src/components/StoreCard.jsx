import { Link } from 'react-router-dom';

const FLOATERS = ['✨', '🔥', '😋', '⭐'];

export default function StoreCard({ store, index }) {
  return (
    <Link to={`/stores/${store.id}`} className="store-card">
      <div className="store-banner">
        <span className="cuisine-tag">{store.cuisine}</span>
        <span className="float-emoji" style={{ top: 14, right: 16 }}>{FLOATERS[index % FLOATERS.length]}</span>
        <span style={{ fontSize: '4.2rem' }}>{store.imageEmoji || '🍽️'}</span>
      </div>
      <div className="store-body">
        <h3>{store.name}</h3>
        <div className="store-meta">
          <span className="rating-pill">★ {store.rating.toFixed(1)}</span>
          <span>⏱ {store.deliveryTimeMins} mins</span>
        </div>
        <p className="store-desc">{store.description}</p>
      </div>
    </Link>
  );
}
