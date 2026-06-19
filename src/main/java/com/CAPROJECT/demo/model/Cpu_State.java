package com.CAPROJECT.demo.model;

import java.util.HashMap;
import java.util.Map;

public class Cpu_State {

    /*
     * Program Counter
     */
    private int pc;

    /*
     * RV32I Register File
     * x0-x31
     */
    private final int[] registers;

    /*
     * Data Memory
     */
    private final int[] memory;

    /*
     * Instruction Memory
     * Address -> Instruction Structure Object
     */
    private final Map<Integer, Instruction_Structure> instructionMemory;

    /*
     * Labels
     * loop -> 8
     */
    private final Map<String, Integer> labelTable;

    public Cpu_State() {
        this.pc = 0;
        this.registers = new int[32];
        this.memory = new int[1024];
        this.instructionMemory = new HashMap<>();
        this.labelTable = new HashMap<>();

        registers[0] = 0;
    }

    // ============================================
    // PC METHODS
    // ============================================

    public int getPc() {
        return pc;
    }

    public void setPc(int pc) {
        this.pc = pc;
    }

    public void incrementPc() {
        pc += 4;
    }

    public void branchPc(int immediate) {
        pc = pc + (immediate * 4);
    }

    // ============================================
    // REGISTER METHODS
    // ============================================

    public int readRegister(int registerNumber) {
        validateRegister(registerNumber);
        return registers[registerNumber];
    }

    public void writeRegister(int registerNumber, int value) {
        validateRegister(registerNumber);
        if (registerNumber == 0) {
            return;
        }
        registers[registerNumber] = value;
    }

    public int[] getRegisters() {
        return registers;
    }

    // ============================================
    // DATA MEMORY METHODS
    // ============================================

    public int[] getMemory() {
        return memory;
    }

    public int loadWord(int address) {
        return memory[address / 4];
    }

    public void storeWord(int address, int value) {
        memory[address / 4] = value;
    }

    // ============================================
    // INSTRUCTION MEMORY
    // ============================================

    public void addInstruction(int address, Instruction_Structure instruction) {
        instructionMemory.put(address, instruction);
    }

    public Instruction_Structure fetchInstruction() {
        return instructionMemory.get(pc);
    }

    public Instruction_Structure getInstructionAt(int address) {
        return instructionMemory.get(address);
    }

    public Map<Integer, Instruction_Structure> getInstructionMemory() {
        return instructionMemory;
    }

    // ============================================
    // LABEL TABLE
    // ============================================

    public void addLabel(String label, int address) {
        labelTable.put(label, address);
    }

    public Integer getLabelAddress(String label) {
        return labelTable.get(label);
    }

    public Map<String, Integer> getLabelTable() {
        return labelTable;
    }

    // ============================================
    // RESET
    // ============================================

    public void reset() {
        pc = 0;
        for (int i = 1; i < 32; i++) {
            registers[i] = 0;
        }
        for (int i = 0; i < memory.length; i++) {
            memory[i] = 0;
        }
        instructionMemory.clear();
        labelTable.clear();
    }

    // ============================================
    // VALIDATION
    // ============================================

    private void validateRegister(int registerNumber) {
        if (registerNumber < 0 || registerNumber > 31) {
            throw new IllegalArgumentException("Invalid register x" + registerNumber);
        }
    }
}