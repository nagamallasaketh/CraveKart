const STEPS = [
  { key: 'PLACED', label: 'Order placed', icon: '🧾' },
  { key: 'PREPARING', label: 'In the kitchen', icon: '👨‍🍳' },
  { key: 'ON_THE_WAY', label: 'On the way', icon: '🛵' },
  { key: 'DELIVERED', label: 'Delivered', icon: '🎉' },
];

export default function OrderTimeline({ status }) {
  if (status === 'CANCELLED') {
    return (
      <div className="timeline">
        <div className="t-step cancelled done">
          <div className="dot">✕</div>
          Order cancelled
        </div>
      </div>
    );
  }
  const currentIdx = STEPS.findIndex((s) => s.key === status);
  return (
    <div className="timeline">
      {STEPS.map((s, i) => (
        <div key={s.key} className={`t-step ${i < currentIdx ? 'done' : ''} ${i === currentIdx ? 'current' : ''}`}>
          <div className="dot">{i < currentIdx ? '✓' : s.icon}</div>
          {s.label}
        </div>
      ))}
    </div>
  );
}
