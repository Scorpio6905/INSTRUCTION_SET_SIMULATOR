import React, { useState } from 'react';
import { executeProgram } from '../api/simulatorApi';
import Toolbar from '../components/Toolbar';
import AssemblyEditor from '../components/AssemblyEditor';
import RegisterPanel from '../components/RegisterPanel';
import InstructionPanel from '../components/InstructionPanel';
import MemoryPanel from '../components/MemoryPanel';
import LabelPanel from '../components/LabelPanel';

export default function SimulatorPage() {
  const [sourceCode, setSourceCode] = useState(
    "start:\naddi x1, x0, 5\naddi x2, x0, 5\nbeq x1, x2, target\naddi x3, x0, 100\ntarget:\naddi x4, x0, 200"
  );
  
  const [cpuState, setCpuState] = useState({
    pc: 0,
    registers: new Array(32).fill(0),
    memory: new Array(1024).fill(0),
    labelTable: {},
    instructionMemory: {}
  });

  const [status, setStatus] = useState("Idle");
  const [viewMode, setViewMode] = useState("Decimal");

  const handleRun = async () => {
    setStatus("Running");
    try {
      const data = await executeProgram(sourceCode);
      setCpuState(data);
      setStatus("Finished");
    } catch (err) {
      setStatus("Error");
    }
  };

  const handleReset = () => {
    setCpuState({
      pc: 0,
      registers: new Array(32).fill(0),
      memory: new Array(1024).fill(0),
      labelTable: {},
      instructionMemory: {}
    });
    setStatus("Idle");
  };

  return (
    <div className="app-layout">
      <Toolbar onRun={handleRun} onReset={handleReset} status={status} pc={cpuState.pc} />
      <div className="workspace-split">
        <div className="left-pane">
          <AssemblyEditor code={sourceCode} onChange={setSourceCode} />
        </div>
        <div className="right-pane">
          <RegisterPanel registers={cpuState.registers} viewMode={viewMode} />
          <InstructionPanel instructionMemory={cpuState.instructionMemory} currentPc={cpuState.pc} />
          <MemoryPanel memory={cpuState.memory} viewMode={viewMode} setViewMode={setViewMode} />
          <LabelPanel labelTable={cpuState.labelTable} />
        </div>
      </div>
    </div>
  );
}