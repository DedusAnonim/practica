package com.example.practica;


public class Group {
    private int id;
    private String language;
    private String level;
    private String intensity;
    private int minSize = 5;
    private int maxSize = 10;
    private int optimalSize = 7;
    private int[] studentIds;
    private int studentCount;
    private Lesson[] lessons;
    private int lessonCount;
    private boolean isActive;

    public Group(int id, String language, String level, String intensity) {
        this.id = id;
        this.language = language;
        this.level = level;
        this.intensity = intensity;
        this.studentIds = new int[50];
        this.studentCount = 0;
        this.lessons = new Lesson[100];
        this.lessonCount = 0;
        this.isActive = true;
    }

    public int getId() { return id; }
    public String getLanguage() { return language; }
    public String getLevel() { return level; }
    public String getIntensity() { return intensity; }
    public int getMinSize() { return minSize; }
    public int getMaxSize() { return maxSize; }
    public int getOptimalSize() { return optimalSize; }
    public boolean isActive() { return isActive; }

    public void setActive(boolean active) { isActive = active; }

    public int[] getStudentIdsArray() {
        int[] copy = new int[studentCount];
        for (int i = 0; i < studentCount; i++) {
            copy[i] = studentIds[i];
        }
        return copy;
    }

    public int getStudentCount() { return studentCount; }

    public boolean addStudent(int studentId) {
        if (studentCount >= maxSize) return false;

        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == studentId) return false;
        }
        studentIds[studentCount] = studentId;
        studentCount++;
        return true;
    }

    public boolean removeStudent(int studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == studentId) {
                // Сдвигаем элементы влево
                for (int j = i; j < studentCount - 1; j++) {
                    studentIds[j] = studentIds[j + 1];
                }
                studentCount--;
                return true;
            }
        }
        return false;
    }

    public boolean isOptimal() {
        return studentCount == optimalSize;
    }

    public boolean isFull() {
        return studentCount >= maxSize;
    }

    public boolean hasPlace() {
        return studentCount < maxSize;
    }

    public boolean canForm() {
        return studentCount >= minSize;
    }

    public int getAvailablePlaces() {
        return maxSize - studentCount;
    }

    public void addLesson(Lesson lesson) {
        if (lessonCount < lessons.length) {
            lessons[lessonCount] = lesson;
            lessonCount++;
        }
    }

    public Lesson[] getLessons() {
        Lesson[] copy = new Lesson[lessonCount];
        for (int i = 0; i < lessonCount; i++) {
            copy[i] = lessons[i];
        }
        return copy;
    }

    public String getInfo() {
        return "Группа #" + id + ": " + language + ", " + level + ", " + intensity +
                " | Студентов: " + studentCount + "/" + maxSize;
    }
}