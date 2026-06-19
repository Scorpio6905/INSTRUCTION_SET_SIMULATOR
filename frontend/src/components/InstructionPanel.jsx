import React from 'react';

export default function InstructionPanel({ instructionMemory, currentPc }) {
  const addresses = Object.keys(instructionMemory || {}).map(Number).sort((a, b) => a - b);

  return (
    <div className="panel">
      <h3>Instruction Memory</h3>
      <div className="list-box">
        {addresses.map((addr) => {
          const ins = instructionMemory[addr];
          const isCurrent = currentPc === addr;
          return (
            <div key={addr} className={`list-row ${isCurrent ? 'active-instruction' : ''}`}>
              <span className="row-ptr">{isCurrent ? '➔' : ''}</span>
              <span className="row-addr">0x{addr.toString(16).toUpperCase()}</span>
              <span className="row-text">{`${ins.opcode} x${ins.rs1}, x${ins.rs2}, ${ins.label}`}</span>
            </div>
          );
        })}
        {addresses.length === 0 && <div className="empty-text">No program loaded in instruction memory</div>}
      </div>
    </div>
  );
}