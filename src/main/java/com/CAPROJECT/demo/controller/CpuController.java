package com.CAPROJECT.demo.controller;

import com.CAPROJECT.demo.model.Cpu_State;
import com.CAPROJECT.demo.model.ProgramRequest;
import com.CAPROJECT.demo.services.Execution;
import com.CAPROJECT.demo.services.Instruction_Parser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cpu")
@CrossOrigin("*")
public class CpuController {

    @Autowired
    private Execution executionService;

    @Autowired
    private Instruction_Parser parser;

    @PostMapping("/execute")
    public Cpu_State execute(@RequestBody ProgramRequest request) {
        Cpu_State cpu = new Cpu_State();

        parser.parse(request.getSourceCode(), cpu);
        executionService.run(cpu);

        return cpu;
    }
}