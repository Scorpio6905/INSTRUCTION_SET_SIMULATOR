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

       if (opcode.equals("sw") || opcode.equals("lw")) {
            // Example: sw x1, 0(x0) -> operands[0] = "x1", operands[1] = "0(x0)"
            int regnum = Integer.parseInt(operands[0].trim().replace("x", ""));
            
            if (opcode.equals("sw")) {
                ins.setrs2(regnum); // The source register containing data to save
            } else {
                ins.setrd(regnum);  // The destination register to load data into
            }

            // Parse the "offset(rs1)" string block
            String[] memparts = operands[1].split("\\(");
            int offset = Integer.parseInt(memparts[0].trim()); // 0
            int rs1 = Integer.parseInt(memparts[1].replace(")", "").trim().replace("x", "")); // 0
            
            ins.setimmediate(offset);
            ins.setrs1(rs1);  }// The base pointer register inside parenthesis is rs1

        else if (execution.isIType(opcode)) {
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