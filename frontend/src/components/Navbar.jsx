import { Link, NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useCart } from '../context/CartContext';

export default function Navbar() {
  const { user, logout, isAdmin } = useAuth();
  const { cart, setOpen } = useCart();
  const navigate = useNavigate();

  const onLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <nav className="navbar">
      <div className="nav-inner">
        <Link to="/" className="logo">
          <span className="logo-mark">🛒</span>
          Crave<em>Kart</em>
        </Link>
        <div className="nav-links">
          <NavLink to="/" end className={({ isActive }) => (isActive ? 'active' : '')}>Stores</NavLink>
          {user && !isAdmin && (
            <NavLink to="/orders" className={({ isActive }) => (isActive ? 'active' : '')}>My Orders</NavLink>
          )}
          {isAdmin && (
            <NavLink to="/admin" className={({ isActive }) => (isActive ? 'active' : '')}>Admin</NavLink>
          )}
        </div>
        <div className="nav-right">
          {user ? (
            <>
              <span className="nav-user">Hey, {user.name.split(' ')[0]} 👋</span>
              <button className="link-btn" onClick={onLogout}>Logout</button>
            </>
          ) : (
            <>
              <Link to="/login" className="link-btn">Login</Link>
              <Link to="/register" className="btn btn-lime btn-sm">Sign up</Link>
            </>
          )}
          {user && !isAdmin && (
            <button className="cart-btn" onClick={() => setOpen(true)}>
              🛒 Kart
              {cart.itemCount > 0 && <span className="cart-count">{cart.itemCount}</span>}
            </button>
          )}
        </div>
      </div>
    </nav>
  );
}
