package com.example.idebackend.service;

import com.example.idebackend.model.FileResponse;
import org.springframework.stereotype.Service;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service
public class FileService {

    private final String workspaceDir = "src/main/resources/workspace/";

    public FileResponse saveFile(String filename, String code) {
        try {
            File file = new File(workspaceDir + filename);
            file.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(file)) { writer.write(code); }
            return new FileResponse(filename, "File saved successfully.", code);
        } catch (IOException e) {
            return new FileResponse(filename, "Error saving file: " + e.getMessage(), null);
        }
    }

    public FileResponse openFile(String filename) {
        try {
            File file = new File(workspaceDir + filename);
            if (!file.exists()) return new FileResponse(filename, "File not found.", null);
            String content = new String(Files.readAllBytes(file.toPath()));
            return new FileResponse(filename, "File loaded successfully.", content);
        } catch (IOException e) {
            return new FileResponse(filename, "Error opening file: " + e.getMessage(), null);
        }
    }

    public List<String> listFiles() {
        File dir = new File(workspaceDir);
        if (!dir.exists()) return new ArrayList<>();
        String[] files = dir.list((d, name) -> name.endsWith(".py") || name.endsWith(".java") || name.endsWith(".js"));
        return files != null ? Arrays.asList(files) : new ArrayList<>();
    }
}
