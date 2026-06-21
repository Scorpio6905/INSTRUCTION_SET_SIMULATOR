package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Service;

@Service
public class Execution {

    private final BranchExecutor branchExecutor;
    private final MemoryExecutor memoryExecutor;
    private final ITypeExecutor iTypeExecutor; // Injected for I-type operations
    int maxAllowedInstructions = Integer.MAX_VALUE;

    public Execution(BranchExecutor branchExecutor, ITypeExecutor iTypeExecutor, MemoryExecutor memoryExecutor) {
        this.branchExecutor = branchExecutor;
        this.iTypeExecutor = iTypeExecutor;
        this.memoryExecutor = memoryExecutor;
    }

    public void run(Cpu_State cpu) {
        int executedCount = 0;

        while (executedCount < maxAllowedInstructions) {
            Instruction_Structure instruction = cpu.fetchInstruction();
            
            if (instruction == null) {
                break;
            }

            String opcode = instruction.getopcode();
            
            if (opcode.equals("sw") || opcode.equals("lw")) {
                memoryExecutor.execute(instruction, cpu);
            }

            else if (isIType(opcode)) {
                iTypeExecutor.execute(instruction, cpu);
            } else {
                // Default handling fallback for B-type branches
                branchExecutor.execute(instruction, cpu);
            }
            
            executedCount++;
        }
    }

    public boolean isIType(String opcode) {
        return switch (opcode) {
            case "addi", "slti", "sltiu", "xori", "ori", "andi", "slli", "srli", "srai" -> true;
            default -> false;
        };
    }

}