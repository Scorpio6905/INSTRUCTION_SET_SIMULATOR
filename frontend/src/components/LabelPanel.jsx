import React from 'react';

export default function LabelPanel({ labelTable }) {
  const labels = Object.keys(labelTable || {});

  return (
    <div className="panel">
      <h3>Symbol Table (Labels)</h3>
      <div className="label-grid">
        {labels.map((name) => (
          <div key={name} className="label-card">
            <span className="lbl-name">{name}:</span>
            <span className="lbl-addr">0x{labelTable[name].toString(16).toUpperCase()}</span>
          </div>
        ))}
        {labels.length === 0 && <div className="empty-text">No labels declared inside source file</div>}
      </div>
    </div>
  );
}