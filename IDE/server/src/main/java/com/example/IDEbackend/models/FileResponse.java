package com.example.idebackend.model;

public class FileResponse {
    private String filename;
    private String message;
    private String code;

    public FileResponse(String filename, String message, String code) {
        this.filename = filename;
        this.message = message;
        this.code = code;
    }

    public String getFilename() { return filename; }
    public String getMessage() { return message; }
    public String getCode() { return code; }
}
