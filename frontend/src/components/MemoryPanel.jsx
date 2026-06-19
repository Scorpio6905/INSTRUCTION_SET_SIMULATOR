import React from 'react';

export default function MemoryPanel({ memory, viewMode, setViewMode }) {
  const hasData = memory.some(val => val !== 0);

  return (
    <div className="panel">
      <div className="panel-header-row">
        <h3>Data Memory</h3>
        <select value={viewMode} onChange={(e) => setViewMode(e.target.value)} className="selector">
          <option value="Decimal">Decimal</option>
          <option value="Hex">Hexadecimal</option>
        </select>
      </div>
      <div className="list-box">
        <table className="mem-table">
          <thead>
            <tr><th>Address</th><th>Value</th></tr>
          </thead>
          <tbody>
            {memory.map((val, idx) => {
              if (val === 0) return null;
              const displayVal = viewMode === "Hex" ? `0x${(val >>> 0).toString(16).toUpperCase()}` : val;
              return (
                <tr key={idx} className="active-mem-row">
                  <td>0x{(idx * 4).toString(16).toUpperCase()}</td>
                  <td><strong>{displayVal}</strong></td>
                </tr>
              );
            })}
            {!hasData && (
              <tr><td colSpan="2" className="empty-text">All 1024 data memory blocks are zero initialized</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}