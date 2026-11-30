import { createContext, useContext, useEffect, useState } from 'react';
import { cartApi } from '../api/client';
import { useAuth } from './AuthContext';

const CartContext = createContext(null);

export function CartProvider({ children }) {
  const { user } = useAuth();
  const [cart, setCart] = useState({ items: [], itemCount: 0, subtotal: 0, deliveryFee: 0, total: 0 });
  const [open, setOpen] = useState(false);
  const [notice, setNotice] = useState(null);

  const refresh = async () => {
    if (!user) {
      setCart({ items: [], itemCount: 0, subtotal: 0, deliveryFee: 0, total: 0 });
      return;
    }
    try {
      setCart(await cartApi.get());
    } catch {
      /* backend down — drawer shows empty */
    }
  };

  useEffect(() => {
    refresh();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [user]);

  const flash = (msg) => {
    setNotice(msg);
    setTimeout(() => setNotice(null), 3200);
  };

  const add = async (menuItemId, quantity = 1) => {
    try {
      const updated = await cartApi.add(menuItemId, quantity);
      setCart(updated);
      setOpen(true);
    } catch (e) {
      // Cross-store conflict → offer to clear & re-add.
      if (e.status === 400 && /another store/i.test(e.message)) {
        if (window.confirm('Your kart has items from another store. Clear it and start a fresh kart?')) {
          await cartApi.clear();
          const updated = await cartApi.add(menuItemId, quantity);
          setCart(updated);
          setOpen(true);
        }
      } else {
        flash(e.message);
      }
    }
  };

  const setQty = async (cartItemId, quantity) => {
    if (quantity <= 0) {
      setCart(await cartApi.remove(cartItemId));
    } else {
      try {
        setCart(await cartApi.update(cartItemId, quantity));
      } catch (e) {
        flash(e.message);
      }
    }
  };

  const removeItem = async (cartItemId) => setCart(await cartApi.remove(cartItemId));
  const clear = async () => {
    await cartApi.clear();
    await refresh();
  };

  return (
    <CartContext.Provider value={{ cart, open, setOpen, add, setQty, removeItem, clear, refresh, notice, flash }}>
      {children}
    </CartContext.Provider>
  );
}

export const useCart = () => useContext(CartContext);
