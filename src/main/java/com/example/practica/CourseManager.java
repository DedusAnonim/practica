package com.example.practica;

import java.time.LocalDate;
import java.util.Random;

public class CourseManager {
    private Student[] students;
    private Group[] groups;
    private Enrollment[] enrollments;
    private Payment[] payments;
    private Application[] applications;
    private Lesson[] lessons;
    private Language[] languages;
    private Random random;
    private int studentCount;
    private int groupCount;
    private int enrollmentCount;
    private int paymentCount;
    private int applicationCount;
    private int lessonCount;
    private int languageCount;
    private int currentPeriod;
    private int totalPeriods;
    private double individualLessonMultiplier = 1.5;

    public CourseManager() {
        // Создаём массивы с запасом (максимум 100 элементов)
        students = new Student[100];
        groups = new Group[100];
        enrollments = new Enrollment[500];
        payments = new Payment[500];
        applications = new Application[500];
        lessons = new Lesson[1000];
        languages = new Language[20];
        random = new Random();
        studentCount = 0;
        groupCount = 0;
        enrollmentCount = 0;
        paymentCount = 0;
        applicationCount = 0;
        lessonCount = 0;
        languageCount = 0;
        currentPeriod = 0;
        totalPeriods = 0;

        // Заполняем языки
        addLanguage(new Language("English", 5000.0));
        addLanguage(new Language("French", 5500.0));
        addLanguage(new Language("German", 6000.0));
        addLanguage(new Language("Japanese", 7000.0));
        addLanguage(new Language("Spanish", 5200.0));
    }

    private void addLanguage(Language lang) {
        if (languageCount < languages.length) {
            languages[languageCount] = lang;
            languageCount++;
        }
    }

    public Language[] getLanguages() {
        Language[] copy = new Language[languageCount];
        for (int i = 0; i < languageCount; i++) {
            copy[i] = languages[i];
        }
        return copy;
    }

    public double getPriceForLanguage(String languageName) {
        for (int i = 0; i < languageCount; i++) {
            if (languages[i].getName().equalsIgnoreCase(languageName)) {
                return languages[i].getBasePrice();
            }
        }
        return 5000.0;
    }

    public Student addStudent(String name, String phone, String email) {
        int newId = studentCount + 1;
        Student student = new Student(newId, name, phone, email);
        if (studentCount < students.length) {
            students[studentCount] = student;
            studentCount++;
        }
        return student;
    }

    public Student getStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s.getId() == id && s.isActive()) {
                return s;
            }
        }
        return null;
    }

    public Student[] getAllStudents() {
        Student[] copy = new Student[studentCount];
        for (int i = 0; i < studentCount; i++) {
            copy[i] = students[i];
        }
        return copy;
    }

    public Student[] getActiveStudents() {
        Student[] active = new Student[studentCount];
        int activeIndex = 0;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].isActive()) {
                active[activeIndex] = students[i];
                activeIndex++;
            }
        }
        Student[] result = new Student[activeIndex];
        for (int i = 0; i < activeIndex; i++) {
            result[i] = active[i];
        }
        return result;
    }

    public Group createGroup(String language, String level, String intensity) {
        int newId = groupCount + 1;
        Group group = new Group(newId, language, level, intensity);
        if (groupCount < groups.length) {
            groups[groupCount] = group;
            groupCount++;
        }
        return group;
    }

    public Group getGroupById(int id) {
        for (int i = 0; i < groupCount; i++) {
            Group g = groups[i];
            if (g.getId() == id && g.isActive()) {
                return g;
            }
        }
        return null;
    }

    public Group findGroup(String language, String level, String intensity) {
        for (int i = 0; i < groupCount; i++) {
            Group g = groups[i];
            if (g.isActive() &&
                    g.getLanguage().equalsIgnoreCase(language) &&
                    g.getLevel().equalsIgnoreCase(level) &&
                    g.getIntensity().equalsIgnoreCase(intensity)) {
                return g;
            }
        }
        return null;
    }

    public Group[] getAllGroups() {
        Group[] copy = new Group[groupCount];
        for (int i = 0; i < groupCount; i++) {
            copy[i] = groups[i];
        }
        return copy;
    }

    public Group[] getActiveGroups() {
        Group[] active = new Group[groupCount];
        int activeIndex = 0;
        for (int i = 0; i < groupCount; i++) {
            if (groups[i].isActive()) {
                active[activeIndex] = groups[i];
                activeIndex++;
            }
        }
        Group[] result = new Group[activeIndex];
        for (int i = 0; i < activeIndex; i++) {
            result[i] = active[i];
        }
        return result;
    }

    public Application addApplication(int studentId, String language, String level, String intensity) {
        Student student = getStudentById(studentId);
        if (student == null) {
            return null;
        }
        Application app = new Application(studentId, language, level, intensity);
        if (applicationCount < applications.length) {
            applications[applicationCount] = app;
            applicationCount++;
        }
        student.addApplication(app);
        return app;
    }

    public Application[] getApplicationsByStatus(String status) {
        Application[] temp = new Application[applicationCount];
        int tempIndex = 0;
        for (int i = 0; i < applicationCount; i++) {
            if (applications[i].getStatus().equals(status)) {
                temp[tempIndex] = applications[i];
                tempIndex++;
            }
        }
        Application[] result = new Application[tempIndex];
        for (int i = 0; i < tempIndex; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    private Application[][] groupApplicationsByKey(Application[] apps, int appsCount) {
        String[] keys = new String[appsCount];
        Application[][] grouped = new Application[appsCount][50];
        int[] groupSizes = new int[appsCount];
        int groupCountTemp = 0;

        for (int i = 0; i < appsCount; i++) {
            Application app = apps[i];
            String key = app.getKey();


            int foundIndex = -1;
            for (int j = 0; j < groupCountTemp; j++) {
                if (keys[j].equals(key)) {
                    foundIndex = j;
                    break;
                }
            }

            if (foundIndex == -1) {

                keys[groupCountTemp] = key;
                grouped[groupCountTemp][0] = app;
                groupSizes[groupCountTemp] = 1;
                groupCountTemp++;
            } else {

                grouped[foundIndex][groupSizes[foundIndex]] = app;
                groupSizes[foundIndex]++;
            }
        }


        Application[][] result = new Application[groupCountTemp][];
        for (int i = 0; i < groupCountTemp; i++) {
            result[i] = new Application[groupSizes[i]];
            for (int j = 0; j < groupSizes[i]; j++) {
                result[i][j] = grouped[i][j];
            }
        }
        return result;
    }

    public void generateRandomApplications(int count) {
        String[] languagesList = {"English", "French", "German", "Japanese", "Spanish"};
        String[] levels = {"Beginner", "Intermediate", "Advanced"};
        String[] intensities = {"Regular", "Intensive", "Supporting"};

        Student[] activeStudents = getActiveStudents();
        if (activeStudents.length == 0) {
            return;
        }

        for (int i = 0; i < count; i++) {
            int studentIndex = random.nextInt(activeStudents.length);
            Student student = activeStudents[studentIndex];
            String language = languagesList[random.nextInt(languagesList.length)];
            String level = levels[random.nextInt(levels.length)];
            String intensity = intensities[random.nextInt(intensities.length)];
            addApplication(student.getId(), language, level, intensity);
        }
    }

    public void randomDropout() {
        Student[] activeStudents = getActiveStudents();
        for (int i = 0; i < activeStudents.length; i++) {
            Student student = activeStudents[i];
            double dropoutChance = 0.05;
            if (random.nextDouble() < dropoutChance) {
                student.setActive(false);
                Group[] allGroups = getAllGroups();
                for (int j = 0; j < allGroups.length; j++) {
                    allGroups[j].removeStudent(student.getId());
                }
            }
        }
    }

    public void mergeGroups() {
        for (int i = 0; i < groupCount; i++) {
            Group g1 = groups[i];
            if (!g1.isActive()) {
                continue;
            }

            for (int j = i + 1; j < groupCount; j++) {
                Group g2 = groups[j];
                if (!g2.isActive()) {
                    continue;
                }

                if (g1.getLanguage().equalsIgnoreCase(g2.getLanguage()) &&
                        g1.getLevel().equalsIgnoreCase(g2.getLevel()) &&
                        g1.getIntensity().equalsIgnoreCase(g2.getIntensity())) {

                    int[] studentsToMove = g2.getStudentIdsArray();
                    for (int k = 0; k < studentsToMove.length; k++) {
                        int studentId = studentsToMove[k];
                        if (g1.hasPlace()) {
                            g1.addStudent(studentId);
                        }
                    }
                    g2.setActive(false);
                }
            }
        }
    }

    public void startModeling(int months) {
        totalPeriods = months * 2;
        currentPeriod = 0;
    }

    public boolean hasNextPeriod() {
        return currentPeriod < totalPeriods;
    }

    public int getCurrentPeriod() {
        return currentPeriod;
    }

    public int getTotalPeriods() {
        return totalPeriods;
    }

    public String processPeriod(LocalDate currentDate) {
        currentPeriod = currentPeriod + 1;
        randomDropout();

        Application[] newApps = getApplicationsByStatus("new");
        if (newApps.length == 0) {
            return "Период " + currentPeriod + ": Нет новых заявок";
        }


        Application[][] groupedApps = groupApplicationsByKey(newApps, newApps.length);

        int groupsCreated = 0;
        int studentsAssigned = 0;
        int individualSuggested = 0;

        for (int groupIndex = 0; groupIndex < groupedApps.length; groupIndex++) {
            Application[] apps = groupedApps[groupIndex];
            if (apps.length == 0) {
                continue;
            }

            Application firstApp = apps[0];
            Group existingGroup = findGroup(firstApp.getLanguage(), firstApp.getLevel(), firstApp.getIntensity());

            if (existingGroup != null) {
                for (int i = 0; i < apps.length; i++) {
                    Application app = apps[i];
                    if (existingGroup.hasPlace()) {
                        existingGroup.addStudent(app.getStudentId());
                        app.setStatus("processed");
                        studentsAssigned = studentsAssigned + 1;
                        Enrollment en = new Enrollment(app.getStudentId(), existingGroup.getId(),
                                currentDate, currentDate.plusDays(14));
                        if (enrollmentCount < enrollments.length) {
                            enrollments[enrollmentCount] = en;
                            enrollmentCount++;
                        }
                        generateInvoice(app.getStudentId(), firstApp.getLanguage(), currentDate);
                    } else {
                        app.setStatus("waiting");
                        individualSuggested = individualSuggested + 1;
                    }
                }
            } else {
                Group newGroup = createGroup(firstApp.getLanguage(), firstApp.getLevel(), firstApp.getIntensity());
                groupsCreated = groupsCreated + 1;
                for (int i = 0; i < apps.length; i++) {
                    Application app = apps[i];
                    if (newGroup.hasPlace()) {
                        newGroup.addStudent(app.getStudentId());
                        app.setStatus("processed");
                        studentsAssigned = studentsAssigned + 1;
                        Enrollment en = new Enrollment(app.getStudentId(), newGroup.getId(),
                                currentDate, currentDate.plusDays(14));
                        if (enrollmentCount < enrollments.length) {
                            enrollments[enrollmentCount] = en;
                            enrollmentCount++;
                        }
                        generateInvoice(app.getStudentId(), firstApp.getLanguage(), currentDate);
                    } else {
                        app.setStatus("waiting");
                        individualSuggested = individualSuggested + 1;
                    }
                }
            }
        }

        mergeGroups();
        promoteStudentsIfNeeded(currentDate);

        return "Период " + currentPeriod + ": Обработано " + newApps.length + " заявок. " +
                "Создано групп: " + groupsCreated + ". Назначено студентов: " + studentsAssigned +
                ". Индивидуальных: " + individualSuggested;
    }

    private void generateInvoice(int studentId, String language, LocalDate currentDate) {
        double basePrice = getPriceForLanguage(language);
        Payment payment = new Payment(studentId, basePrice, language, currentDate, currentDate.plusDays(14));
        if (paymentCount < payments.length) {
            payments[paymentCount] = payment;
            paymentCount++;
        }
        Student student = getStudentById(studentId);
        if (student != null) {
            student.addPayment(payment);
        }
    }

    public void markPaymentPaid(int studentId, int paymentIndex) {
        int foundIndex = -1;
        int currentIndex = 0;
        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getStudentId() == studentId) {
                if (currentIndex == paymentIndex) {
                    foundIndex = i;
                    break;
                }
                currentIndex = currentIndex + 1;
            }
        }
        if (foundIndex != -1) {
            payments[foundIndex].setStatus("paid");
        }
    }

    public void checkExpiredPayments(LocalDate currentDate) {
        for (int i = 0; i < paymentCount; i++) {
            Payment payment = payments[i];
            if (!payment.isPaid() && currentDate.isAfter(payment.getPeriodEnd())) {
                payment.setStatus("failed");
                Student student = getStudentById(payment.getStudentId());
                if (student != null) {
                    student.setActive(false);
                    for (int j = 0; j < groupCount; j++) {
                        groups[j].removeStudent(student.getId());
                    }
                }
            }
        }
    }

    private void promoteStudentsIfNeeded(LocalDate currentDate) {
        for (int i = 0; i < enrollmentCount; i++) {
            Enrollment enrollment = enrollments[i];
            if (!enrollment.isActive(currentDate)) {
                Group group = getGroupById(enrollment.getGroupId());
                Student student = getStudentById(enrollment.getStudentId());
                if (group != null && student != null && student.isActive()) {
                    String currentLevel = group.getLevel();
                    String nextLevel = getNextLevel(currentLevel);
                    if (nextLevel != null) {
                        Application newApp = addApplication(student.getId(), group.getLanguage(), nextLevel, group.getIntensity());
                        if (newApp != null) {
                            newApp.setStatus("new");
                        }
                    }
                }
            }
        }
    }

    private String getNextLevel(String currentLevel) {
        if (currentLevel.equalsIgnoreCase("Beginner")) {
            return "Intermediate";
        }
        if (currentLevel.equalsIgnoreCase("Intermediate")) {
            return "Advanced";
        }
        return null;
    }

    public String getStatistics() {
        Student[] activeStudents = getActiveStudents();
        Group[] activeGroups = getActiveGroups();

        String result = "=== СТАТИСТИКА ===\n";
        result = result + "Всего студентов: " + studentCount + "\n";
        result = result + "Активных студентов: " + activeStudents.length + "\n";
        result = result + "Всего групп: " + groupCount + "\n";
        result = result + "Активных групп: " + activeGroups.length + "\n";
        result = result + "Всего заявок: " + applicationCount + "\n";
        result = result + "Всего платежей: " + paymentCount + "\n";

        int totalStudentsInGroups = 0;
        for (int i = 0; i < activeGroups.length; i++) {
            totalStudentsInGroups = totalStudentsInGroups + activeGroups[i].getStudentCount();
        }
        if (activeGroups.length > 0) {
            result = result + "Средний размер группы: " + (totalStudentsInGroups / activeGroups.length) + "\n";
        }


        String[] languageNames = new String[20];
        int[] languageCounts = new int[20];
        int languageNamesCount = 0;

        String[] levelNames = new String[10];
        int[] levelCounts = new int[10];
        int levelNamesCount = 0;

        for (int i = 0; i < enrollmentCount; i++) {
            Enrollment enrollment = enrollments[i];
            Group group = getGroupById(enrollment.getGroupId());
            if (group != null && group.isActive()) {
                String lang = group.getLanguage();
                String level = group.getLevel();


                int langIndex = -1;
                for (int j = 0; j < languageNamesCount; j++) {
                    if (languageNames[j].equals(lang)) {
                        langIndex = j;
                        break;
                    }
                }
                if (langIndex == -1) {
                    languageNames[languageNamesCount] = lang;
                    languageCounts[languageNamesCount] = 1;
                    languageNamesCount++;
                } else {
                    languageCounts[langIndex]++;
                }


                int levelIndex = -1;
                for (int j = 0; j < levelNamesCount; j++) {
                    if (levelNames[j].equals(level)) {
                        levelIndex = j;
                        break;
                    }
                }
                if (levelIndex == -1) {
                    levelNames[levelNamesCount] = level;
                    levelCounts[levelNamesCount] = 1;
                    levelNamesCount++;
                } else {
                    levelCounts[levelIndex]++;
                }
            }
        }

        result = result + "\nПо языкам\n";
        for (int i = 0; i < languageNamesCount; i++) {
            result = result + languageNames[i] + ": " + languageCounts[i] + " студентов\n";
        }

        result = result + "\nПо уровням\n";
        for (int i = 0; i < levelNamesCount; i++) {
            result = result + levelNames[i] + ": " + levelCounts[i] + " студентов\n";
        }

        return result;
    }

    public String getGroupsList() {
        Group[] activeGroups = getActiveGroups();
        if (activeGroups.length == 0) {
            return "Групп пока нет";
        }
        String result = "СПИСОК ГРУПП\n";
        for (int i = 0; i < activeGroups.length; i++) {
            result = result + activeGroups[i].getInfo() + "\n";
        }
        return result;
    }

    public String getStudentsList() {
        Student[] activeStudents = getActiveStudents();
        if (activeStudents.length == 0) {
            return "Студентов пока нет";
        }
        String result = "СПИСОК СТУДЕНТОВ\n";
        for (int i = 0; i < activeStudents.length; i++) {
            Student s = activeStudents[i];
            result = result + "ID=" + s.getId() + ", " + s.getName() +
                    ", тел: " + s.getPhone() + ", email: " + s.getEmail() +
                    ", оплачено: " + s.getTotalPaid() + " руб.\n";
        }
        return result;
    }

    public void clearAll() {
        studentCount = 0;
        groupCount = 0;
        enrollmentCount = 0;
        paymentCount = 0;
        applicationCount = 0;
        lessonCount = 0;
        currentPeriod = 0;
        totalPeriods = 0;
    }
}