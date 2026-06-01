package com.example.practica;

import java.util.ArrayList;
import java.util.List;

public class Language {
    private String name;
    private double basePrice;

    public Language(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public static List<Language> getDefaultLanguages() {
        List<Language> languages = new ArrayList<>();
        languages.add(new Language("English", 5000.0));
        languages.add(new Language("French", 5500.0));
        languages.add(new Language("German", 6000.0));
        languages.add(new Language("Japanese", 7000.0));
        languages.add(new Language("Spanish", 5200.0));
        return languages;
    }
}
