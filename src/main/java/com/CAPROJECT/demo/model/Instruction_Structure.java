package com.CAPROJECT.demo.model;

public class Instruction_Structure {
    
    public String opcode;  
    public int rs1;
    public int rs2;
    public int rd; // Added for I-Type instructions
    public String label;
    public String funct3;
    public int immediate;

    public String getOpcode() { return opcode; }
    public int getRs1() { return rs1; }
    public int getRs2() { return rs2; }
    public int getRd() { return rd; } // Added
    public String getfunct3() { return funct3; }
    public String getLabel() { return label; }
    public int getImmediate() { return immediate; }
    
    public void setOpcode(String opcode) { this.opcode = opcode; }
    public void setRs1(int rs1) { this.rs1 = rs1; }
    public void setRs2(int rs2) { this.rs2 = rs2; }
    public void setRd(int rd) { this.rd = rd; } // Added
    public void setLabel(String label) { this.label = label; }
    public void setFunct3(String funct3) { this.funct3 = funct3; }
    public void setImmediate(int immediate) { this.immediate = immediate; }
}