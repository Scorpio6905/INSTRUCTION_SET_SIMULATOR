import React from 'react';

export default function RegisterPanel({ registers, viewMode }) {
  return (
    <div className="panel">
      <h3>Register File</h3>
      <div className="register-grid">
        {registers.map((val, idx) => {
          const displayVal = viewMode === "Hex" ? `0x${(val >>> 0).toString(16).toUpperCase()}` : val;
          return (
            <div key={idx} className="register-card">
              <span className="reg-name">x{idx}</span>
              <span className="reg-val">{displayVal}</span>
            </div>
          );
        })}
      </div>
    </div>
  );
}