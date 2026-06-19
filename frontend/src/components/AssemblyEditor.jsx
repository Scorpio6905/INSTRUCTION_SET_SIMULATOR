import React from 'react';

export default function AssemblyEditor({ code, onChange }) {
  const lineCount = code.split('\n').length;
  const lineNumbers = Array.from({ length: lineCount }, (_, i) => i + 1);

  return (
    <div className="editor-container">
      <div className="line-gutter">
        {lineNumbers.map((num) => (
          <span key={num}>{num}</span>
        ))}
      </div>
      <textarea
        value={code}
        onChange={(e) => onChange(e.target.value)}
        className="code-textarea"
        spellCheck="false"
        placeholder="# Write your RISC-V branches here..."
      />
    </div>
  );
}