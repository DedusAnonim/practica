package com.example.practica;

public class Application {
    private int studentId;
    private String language;
    private String level;
    private String intensity;
    private String status;

    public Application(int studentId, String language, String level, String intensity) {
        this.studentId = studentId;
        this.language = language;
        this.level = level;
        this.intensity = intensity;
        this.status = "new";
    }

    public int getStudentId() { return studentId; }
    public String getLanguage() { return language; }
    public String getLevel() { return level; }
    public String getIntensity() { return intensity; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (status.equals("new") || status.equals("processed") ||
                status.equals("waiting") || status.equals("rejected")) {
            this.status = status;
        }
    }

    public String getKey() {
        return language + "|" + level + "|" + intensity;
    }
}