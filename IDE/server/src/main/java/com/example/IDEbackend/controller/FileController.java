package com.example.idebackend.controller;

import com.example.idebackend.model.FileRequest;
import com.example.idebackend.model.FileResponse;
import com.example.idebackend.service.FileService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/save")
    public FileResponse saveFile(@RequestBody FileRequest request) {
        return fileService.saveFile(request.getFilename(), request.getCode());
    }

    @GetMapping("/open")
    public FileResponse openFile(@RequestParam String filename) {
        return fileService.openFile(filename);
    }

    @GetMapping("/list")
    public List<String> listFiles() {
        return fileService.listFiles();
    }
}
