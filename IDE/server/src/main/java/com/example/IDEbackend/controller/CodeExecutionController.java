package com.example.idebackend.controller;

import com.example.idebackend.service.CodeExecutorService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CodeExecutionController {

    private final CodeExecutorService executorService;

    public CodeExecutionController(CodeExecutorService executorService) {
        this.executorService = executorService;
    }

    @PostMapping("/run")
    public Map<String, String> runCode(@RequestBody CodeRequest request) throws Exception {
        return executorService.executeCode(request.getLanguage(), request.getCode());
    }
}
