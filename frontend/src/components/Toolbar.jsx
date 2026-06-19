import React from 'react';

export default function Toolbar({ onRun, onReset, status, pc }) {
  const statusColors = { Idle: '#a0aec0', Running: '#4fd1c5', Finished: '#48bb78', Error: '#f56565' };

  return (
    <div className="toolbar">
      <div className="toolbar-left">
        <h2>RISC-V INSTRUCTION SIMULATOR</h2>
        <button className="btn run-btn" onClick={onRun} disabled={status === 'Running'}>
          {status === 'Running' ? '⏳ Running...' : '▶ Run'}
        </button>
        <button className="btn reset-btn" onClick={onReset}>↺ Reset</button>
      </div>
      <div className="toolbar-right">
        <div className="pc-badge">PC: {pc}</div>
        <div className="status-badge">
          Status: <span style={{ color: statusColors[status] }}>{status}</span>
        </div>
      </div>
    </div>
  );
}