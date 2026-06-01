package com.example.practica;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.time.LocalDate;

public class MainController {
    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private TextField studentIdField;
    @FXML private TextField languageField;
    @FXML private TextField levelField;
    @FXML private TextField intensityField;
    @FXML private TextField randomAppsCountField;
    @FXML private TextField monthsField;
    @FXML private TextArea logArea;

    private CourseManager manager;

    @FXML
    public void initialize() {
        manager = new CourseManager();
        log("Система запущена!");


        Language[] languages = manager.getLanguages();
        String langs = "Доступные языки: ";
        for (int i = 0; i < languages.length; i++) {
            Language lang = languages[i];
            langs = langs + lang.getName() + "(" + lang.getBasePrice() + ") ";
        }
        log(langs);
    }

    private void log(String message) {
        logArea.appendText(message + "\n");
    }

    @FXML
    private void onAddStudent() {
        String name = nameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            log("Ошибка: заполните все поля студента");
            return;
        }

        Student s = manager.addStudent(name, phone, email);
        log("Добавлен студент: ID=" + s.getId() + ", " + s.getName());

        nameField.clear();
        phoneField.clear();
        emailField.clear();
    }

    @FXML
    private void onAddApplication() {
        String idText = studentIdField.getText();
        String language = languageField.getText();
        String level = levelField.getText();
        String intensity = intensityField.getText();

        if (idText.isEmpty() || language.isEmpty() || level.isEmpty() || intensity.isEmpty()) {
            log("Ошибка: заполните все поля заявки");
            return;
        }

        int studentId;
        try {
            studentId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            log("Ошибка: ID студента должно быть числом");
            return;
        }

        Application app = manager.addApplication(studentId, language, level, intensity);
        if (app == null) {
            log("Ошибка: студент с ID " + studentId + " не найден");
        } else {
            log("Заявка подана: язык=" + language + ", уровень=" + level + ", интенсивность=" + intensity);
        }

        studentIdField.clear();
        languageField.clear();
        levelField.clear();
        intensityField.clear();
    }

    @FXML
    private void onGenerateRandomApps() {
        String countText = randomAppsCountField.getText();
        if (countText.isEmpty()) {
            log("Ошибка: введите количество случайных заявок");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(countText);
        } catch (NumberFormatException e) {
            log("Ошибка: количество должно быть числом");
            return;
        }
        manager.generateRandomApplications(count);
        log("Сгенерировано " + count + " случайных заявок");
        randomAppsCountField.clear();
    }

    @FXML
    private void onStartModeling() {
        String monthsText = monthsField.getText();
        if (monthsText.isEmpty()) {
            log("Ошибка: введите количество месяцев (3-12)");
            return;
        }
        int months;
        try {
            months = Integer.parseInt(monthsText);
            if (months < 3 || months > 12) {
                log("Ошибка: количество месяцев должно быть от 3 до 12");
                return;
            }
        } catch (NumberFormatException e) {
            log("Ошибка: количество месяцев должно быть числом");
            return;
        }
        manager.startModeling(months);
        log("Запущено моделирование на " + months + " месяцев (" + (months * 2) + " периодов)");
        monthsField.clear();
    }

    @FXML
    private void onNextPeriod() {
        if (!manager.hasNextPeriod()) {
            log("Моделирование завершено! Нажмите 'Показать статистику' для итогов");
            return;
        }
        manager.checkExpiredPayments(LocalDate.now());
        String result = manager.processPeriod(LocalDate.now());
        log(result);

        if (!manager.hasNextPeriod()) {
            log("МОДЕЛИРОВАНИЕ ЗАВЕРШЕНО");
        }
    }

    @FXML
    private void onProcessPeriod() {
        manager.checkExpiredPayments(LocalDate.now());
        String result = manager.processPeriod(LocalDate.now());
        log(result);
    }

    @FXML
    private void onShowStats() {
        String stats = manager.getStatistics();
        log(stats);
    }

    @FXML
    private void onShowGroups() {
        String groups = manager.getGroupsList();
        log(groups);
    }

    @FXML
    private void onShowStudents() {
        String students = manager.getStudentsList();
        log(students);
    }

    @FXML
    private void onMarkPayment() {
        String idText = studentIdField.getText();
        if (idText.isEmpty()) {
            log("Ошибка: введите ID студента для оплаты");
            return;
        }
        int studentId;
        try {
            studentId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            log("Ошибка: ID должно быть числом");
            return;
        }
        manager.markPaymentPaid(studentId, 0);
        log("Отмечен первый платеж студента ID " + studentId + " как оплаченный");
    }

    @FXML
    private void onClearAll() {
        manager.clearAll();
        log("ВСЕ ДАННЫЕ ОЧИЩЕНЫ");
    }
}