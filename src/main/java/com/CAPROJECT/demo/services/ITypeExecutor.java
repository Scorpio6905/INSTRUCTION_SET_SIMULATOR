package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Component;

@Component
public class ITypeExecutor {

    public void execute(Instruction_Structure instruction, Cpu_State cpu) {
        String opcode = instruction.getOpcode();
        int rs1Value = cpu.readRegister(instruction.getRs1());
        int imm = instruction.getImmediate();
        int rd = instruction.getRd();
        
        int result = switch (opcode) {
            case "addi" -> rs1Value + imm;
            case "slti" -> rs1Value < imm ? 1 : 0;
            case "sltiu" -> Integer.compareUnsigned(rs1Value, imm) < 0 ? 1 : 0;
            case "xori" -> rs1Value ^ imm;
            case "ori"  -> rs1Value | imm;
            case "andi" -> rs1Value & imm;
            case "slli" -> rs1Value << (imm & 0x1F); // Shift amounts bounded to 5 bits (0-31)
            case "srli" -> rs1Value >>> (imm & 0x1F); // Logical right shift
            case "srai" -> rs1Value >> (imm & 0x1F);  // Arithmetic right shift
            default -> throw new RuntimeException("Unsupported I-Type instruction: " + opcode);
        };

        // Complete writeback step to destination register
        cpu.writeRegister(rd, result);
        
        // Advance to next sequential instruction
        cpu.incrementPc();
    }
}