package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Component;

@Component
public class ITypeExecutor {

    public void execute(Instruction_Structure instruction, Cpu_State cpu) {
        String opcode = instruction.getopcode();
        int rs1value = cpu.readRegister(instruction.getrs1());
        int imm = instruction.getimmediate();
        int rd = instruction.getrd();
        
        int result = switch (opcode) {
            case "addi" -> rs1value + imm;
            case "slti" -> rs1value < imm ? 1 : 0;
            case "sltiu" -> Integer.compareUnsigned(rs1value, imm) < 0 ? 1 : 0;
            case "xori" -> rs1value ^ imm;
            case "ori"  -> rs1value | imm;
            case "andi" -> rs1value & imm;
            case "slli" -> rs1value << (imm & 0x1F); // Shift amounts limited to 5 bits (0-31)
            case "srli" -> rs1value >>> (imm & 0x1F); // Logical right shift
            case "srai" -> rs1value >> (imm & 0x1F);  // Arithmetic right shift
            default -> throw new RuntimeException("Unsupported I-Type instruction: " + opcode);
        };

        // WriteBack to Destination Register
        cpu.writeRegister(rd, result);
        
        // Pc incremented to point to next sequential instruction
        cpu.incrementPc();
    }
}