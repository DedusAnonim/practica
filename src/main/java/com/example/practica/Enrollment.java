package com.example.practica;

import java.time.LocalDate;

public class Enrollment {
    private int studentId;
    private int groupId;
    private LocalDate startDate;
    private LocalDate endDate;

    public Enrollment(int studentId, int groupId, LocalDate startDate, LocalDate endDate) {
        this.studentId = studentId;
        this.groupId = groupId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getStudentId() { return studentId; }
    public int getGroupId() { return groupId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    public boolean isActive(LocalDate currentDate) {
        return !currentDate.isBefore(startDate) && !currentDate.isAfter(endDate);
    }
}