package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Instruction_Parser {

    @Autowired
    private Execution execution;

    public void parse(String sourceCode, Cpu_State cpu) {
        cpu.reset();
        String[] lines = sourceCode.split("\n");
        System.out.println(lines);
        BuildLabelTable(lines, cpu);
        LoadInstructions(lines, cpu);
    }

    private void BuildLabelTable(String[] lines, Cpu_State cpu) {
        int address = 0;
        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }

            if (line.contains(":")) {
                String[] parts = line.split(":");
                String label = parts[0].trim();
                cpu.addLabel(label, address);

                if (parts.length > 1) {
                    address += 4;
                }
            } else {
                address += 4;
            }
        }
    }

    private void LoadInstructions(String[] lines, Cpu_State cpu) {
        int address = 0;
        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }

            if (line.contains(":")) {
                String[] parts = line.split(":");
                if (parts.length > 1) {
                    String instruction = parts[1].trim();
                    if (!instruction.isEmpty()) {
                        Instruction_Structure parsed = parseInstruction(instruction);
                        cpu.addInstruction(address, parsed);
                        address += 4;
                    }
                }
            } else {
                Instruction_Structure parsed = parseInstruction(line);
                cpu.addInstruction(address, parsed);
                address += 4;
            }
        }
    }

    private Instruction_Structure parseInstruction(String instruction) {
        Instruction_Structure ins = new Instruction_Structure();
        String[] bytes = instruction.split(" ", 2);
        String opcode = bytes[0].toLowerCase().trim();
        ins.setopcode(opcode);

        String[] operands = bytes[1].split(",");

        if (execution.isIType(opcode)) {
            // I-Type Layout: (e.g., addi x1, x2, 10)
            ins.setrd(Integer.parseInt(operands[0].trim().replace("x", "")));
            ins.setrs1(Integer.parseInt(operands[1].trim().replace("x", "")));
            ins.setimmediate(Integer.parseInt(operands[2].trim()));
        } else {
            // B-Type Layout: opcode rs1, rs2, label (e.g., beq x1, x2, loop)
            ins.setrs1(Integer.parseInt(operands[0].trim().replace("x", "")));
            ins.setrs2(Integer.parseInt(operands[1].trim().replace("x", "")));
            ins.setlabel(operands[2].trim());
        }

        return ins;
    }

  
}