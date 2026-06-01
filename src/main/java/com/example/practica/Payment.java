package com.example.practica;

import java.time.LocalDate;

public class Payment {
    private int studentId;
    private double amount;
    private String language;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private String status;

    public Payment(int studentId, double amount, String language, LocalDate periodStart, LocalDate periodEnd) {
        this.studentId = studentId;
        this.amount = amount;
        this.language = language;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.status = "pending";
    }

    public int getStudentId() { return studentId; }
    public double getAmount() { return amount; }
    public String getLanguage() { return language; }
    public LocalDate getPeriodStart() { return periodStart; }
    public LocalDate getPeriodEnd() { return periodEnd; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (status.equals("pending") || status.equals("paid") || status.equals("failed")) {
            this.status = status;
        }
    }

    public boolean isPaid() { return status.equals("paid"); }
}