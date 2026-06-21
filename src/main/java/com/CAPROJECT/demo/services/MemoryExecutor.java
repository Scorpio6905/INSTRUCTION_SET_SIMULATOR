package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Component;

@Component
public class MemoryExecutor {

    public void execute(Instruction_Structure instruction, Cpu_State cpu) {
        String opcode = instruction.getopcode();
        int baseAddress = cpu.readRegister(instruction.getrs1());
        int offset = instruction.getimmediate();
        int targetAddress = baseAddress + offset; // Absolute word byte address (e.g., 0, 4, 8)

        if (opcode.equals("sw")) {
            // Read data out from rs2 and store it as a full word
            int valueToStore = cpu.readRegister(instruction.getrs2());
            cpu.storeWord(targetAddress, valueToStore);
        } else if (opcode.equals("lw")) {
            // Load a full word and write it directly into rd
            int loadedValue = cpu.loadWord(targetAddress);
            cpu.writeRegister(instruction.getrd(), loadedValue);
        }

        cpu.incrementPc();
    }
}