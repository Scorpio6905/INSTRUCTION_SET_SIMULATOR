package com.CAPROJECT.demo.services;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.Instruction_Structure;
import org.springframework.stereotype.Component;

@Component
public class Instruction_Parser {

    public void parse(String sourceCode, Cpu_State cpu) {
        cpu.reset();
        String[] lines = sourceCode.split("\\r?\\n");
        buildLabelTable(lines, cpu);
        loadInstructions(lines, cpu);
    }

    private void buildLabelTable(String[] lines, Cpu_State cpu) {
        int address = 0;
        for (String line : lines) {
            line = cleanLine(line);
            if (line.isEmpty()) {
                continue;
            }

            if (line.contains(":")) {
                String[] parts = line.split(":", 2);
                String label = parts[0].trim();
                cpu.addLabel(label, address);

                if (parts.length > 1 && !parts[1].trim().isEmpty()) {
                    address += 4;
                }
            } else {
                address += 4;
            }
        }
    }

    private void loadInstructions(String[] lines, Cpu_State cpu) {
        int address = 0;
        for (String line : lines) {
            line = cleanLine(line);
            if (line.isEmpty()) {
                continue;
            }

            if (line.contains(":")) {
                String[] parts = line.split(":", 2);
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
        String[] parts = instruction.split("\\s+", 2);
        String opcode = parts[0].toLowerCase().trim();
        ins.setOpcode(opcode);

        String[] operands = parts[1].split(",");

        if (isIType(opcode)) {
            // I-Type Layout: opcode rd, rs1, immediate (e.g., addi x1, x2, 10)
            ins.setRd(Integer.parseInt(operands[0].trim().replace("x", "")));
            ins.setRs1(Integer.parseInt(operands[1].trim().replace("x", "")));
            ins.setImmediate(Integer.parseInt(operands[2].trim()));
        } else {
            // B-Type Layout: opcode rs1, rs2, label (e.g., beq x1, x2, loop)
            ins.setRs1(Integer.parseInt(operands[0].trim().replace("x", "")));
            ins.setRs2(Integer.parseInt(operands[1].trim().replace("x", "")));
            ins.setLabel(operands[2].trim());
        }

        return ins;
    }

    private boolean isIType(String opcode) {
        return switch (opcode) {
            case "addi", "slti", "sltiu", "xori", "ori", "andi", "slli", "srli", "srai" -> true;
            default -> false;
        };
    }

    private String cleanLine(String line) {
        if (line == null) {
            return "";
        }
        int commentIndex = line.indexOf("#");
        if (commentIndex != -1) {
            line = line.substring(0, commentIndex);
        }
        return line.trim();
    }
}