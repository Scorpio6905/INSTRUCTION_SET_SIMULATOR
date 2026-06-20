package com.CAPROJECT.demo.model;

public class Instruction_Structure {
    
    public String opcode;  
    public int rs1;
    public int rs2;
    public int rd; // Added for I-Type instructions
    public String label;
    public String funct3;
    public int immediate;

    public String getopcode() { return opcode; }
    public int getrs1() { return rs1; }
    public int getrs2() { return rs2; }
    public int getrd() { return rd; } 
    public String getfunct3() { return funct3; }
    public String getlabel() { return label; }
    public int getimmediate() { return immediate; }
    
    public void setopcode(String opcode) { this.opcode = opcode; }
    public void setrs1(int rs1) { this.rs1 = rs1; }
    public void setrs2(int rs2) { this.rs2 = rs2; }
    public void setrd(int rd) { this.rd = rd; } 
    public void setlabel(String label) { this.label = label; }
    public void setfunct3(String funct3) { this.funct3 = funct3; }
    public void setimmediate(int immediate) { this.immediate = immediate; }
}