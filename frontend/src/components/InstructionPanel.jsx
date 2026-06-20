import React from 'react';

export default function InstructionPanel({ instructionMemory, currentPc }) {
  const addresses = Object.keys(instructionMemory || {}).map(Number).sort((a, b) => a - b);

  // Helper function to format the instruction text cleanly based on type
  const formatInstructionText = (ins) => {
    if (!ins) return "";
    
    const opcode = ins.opcode ? ins.opcode.toLowerCase() : "";

    // 1. ALWAYS check for B-type first! 
    // If it has a valid label string, it's a branch instruction.
    if (ins.label && typeof ins.label === 'string' && ins.label.trim() !== "") {
      return `${opcode} x${ins.rs1}, x${ins.rs2}, ${ins.label}`;
    }
    
    // 2. If it has no label, check if it's a valid I-type instruction
    if (ins.rd !== undefined && ins.rd !== null) {
      return `${opcode} x${ins.rd}, x${ins.rs1}, ${ins.immediate}`;
    }
    
    // 3. Fallback structure just in case data is partially corrupt
    return `${opcode} x${ins.rs1 || 0}, x${ins.rs2 || 0}`;
  };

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
              {/* Dynamic instruction string injection */}
              <span className="row-text">{formatInstructionText(ins)}</span>
            </div>
          );
        })}
        {addresses.length === 0 && <div className="empty-text">No program loaded in instruction memory</div>}
      </div>
    </div>
  );
}