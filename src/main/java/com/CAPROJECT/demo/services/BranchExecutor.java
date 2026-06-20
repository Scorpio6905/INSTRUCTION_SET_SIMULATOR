package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Component;

@Component
public class BranchExecutor {

    public boolean execute(Instruction_Structure instruction, Cpu_State cpu) {
        String opcode = instruction.getopcode();
        
        int value1 = cpu.readRegister(instruction.getrs1());
        int value2 = cpu.readRegister(instruction.getrs2());
        String label = instruction.getlabel();

        boolean branchTaken = switch (opcode) {
            case "beq" -> value1 == value2;
            case "bne" -> value1 != value2;
            case "blt" -> value1 < value2;
            case "bge" -> value1 >= value2;
            case "bltu" -> Integer.compareUnsigned(value1, value2) < 0;
            case "bgeu" -> Integer.compareUnsigned(value1, value2) >= 0;
            default -> throw new RuntimeException("Unsupported branch: " + opcode);
        };

        if (branchTaken) {
            Integer targetAddress = cpu.getLabelAddress(label);
            if (targetAddress == null) {
                throw new RuntimeException("Label not found: " + label);
            }
            cpu.setPc(targetAddress);
        } else {
            cpu.incrementPc();
        }

        return branchTaken;
    }
}