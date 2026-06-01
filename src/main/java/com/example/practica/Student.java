package com.example.practica;

public class Student {
    private int id;
    private String name;
    private String phone;
    private String email;
    private boolean isActive;
    private Application[] applications;
    private int applicationCount;
    private Payment[] payments;
    private int paymentCount;

    public Student(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.isActive = true;
        this.applications = new Application[50];
        this.applicationCount = 0;
        this.payments = new Payment[50];
        this.paymentCount = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public boolean isActive() { return isActive; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setActive(boolean active) { isActive = active; }

    public Application[] getApplications() {
        Application[] copy = new Application[applicationCount];
        for (int i = 0; i < applicationCount; i++) {
            copy[i] = applications[i];
        }
        return copy;
    }

    public Payment[] getPayments() {
        Payment[] copy = new Payment[paymentCount];
        for (int i = 0; i < paymentCount; i++) {
            copy[i] = payments[i];
        }
        return copy;
    }

    public void addApplication(Application app) {
        if (applicationCount < applications.length) {
            applications[applicationCount] = app;
            applicationCount++;
        }
    }

    public void addPayment(Payment payment) {
        if (paymentCount < payments.length) {
            payments[paymentCount] = payment;
            paymentCount++;
        }
    }

    public Application apply(String language, String level, String intensity) {
        Application app = new Application(id, language, level, intensity);
        addApplication(app);
        return app;
    }

    public double getTotalPaid() {
        double total = 0;
        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].isPaid()) {
                total = total + payments[i].getAmount();
            }
        }
        return total;
    }
}