package com.example.idebackend.service;

import org.springframework.stereotype.Service;
import java.io.*;
import java.util.*;

@Service
public class CodeExecutorService {

    public Map<String, String> executeCode(String language, String code) throws Exception {
        Map<String, String> result = new HashMap<>();
        File tempFile;
        ProcessBuilder pb;

        switch (language.toLowerCase()) {
            case "python":
                tempFile = new File("TempCode.py");
                writeToFile(tempFile, code);
                pb = new ProcessBuilder("python3", tempFile.getAbsolutePath());
                break;

            case "javascript":
                tempFile = new File("TempCode.js");
                writeToFile(tempFile, code);
                pb = new ProcessBuilder("node", tempFile.getAbsolutePath());
                break;

            case "java":
                tempFile = new File("TempCode.java");
                writeToFile(tempFile, code);
                Process compile = new ProcessBuilder("javac", tempFile.getAbsolutePath()).start();
                int compileExit = compile.waitFor();
                if (compileExit != 0) {
                    result.put("stdout", "");
                    result.put("stderr", "Compilation failed.");
                    return result;
                }
                pb = new ProcessBuilder("java", "TempCode");
                break;

            default:
                result.put("stdout", "");
                result.put("stderr", "Unsupported language: " + language);
                return result;
        }

        pb.redirectErrorStream(true);
        Process process = pb.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) output.append(line).append("\n");

        int exitCode = process.waitFor();
        result.put("stdout", output.toString());
        result.put("stderr", exitCode == 0 ? "" : "Execution failed with exit code " + exitCode);
        return result;
    }

    private void writeToFile(File file, String code) throws IOException {
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
    }
}
