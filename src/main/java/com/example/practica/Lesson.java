package com.example.practica;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Lesson {
    private int groupId;
    private LocalDateTime dateTime;
    private String tema;
    private Map<Integer, Boolean> attendance;

    public Lesson(int groupId, LocalDateTime dateTime, String tema) {
        this.groupId = groupId;
        this.dateTime = dateTime;
        this.tema = tema;
        this.attendance = new HashMap<>();
    }

    public int getGroupId() { return groupId; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getTema() { return tema; }

    public void markAttendance(int studentId, boolean present) {
        attendance.put(studentId, present);
    }

    public boolean isPresent(int studentId) {
        if (attendance.containsKey(studentId)) {
            return attendance.get(studentId);
        }
        return false;
    }

    public double getAttendanceRate() {
        if (attendance.isEmpty()) return 0.0;
        int presentCount = 0;
        for (boolean present : attendance.values()) {
            if (present) presentCount++;
        }
        return (double) presentCount / attendance.size();
    }
}