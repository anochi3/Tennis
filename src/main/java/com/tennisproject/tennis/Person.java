package com.tennisproject.tennis;

import java.time.LocalDate;
import java.time.Period;

public class Person {
    private final String birthName;
    private String currentName;
    private String firstName;
    private String nickname;
    private final LocalDate birthDate;
    private final String birthPlace;
    private final LocalDate deathDate;
    private final Gender gender;
    private String nationality;
    private int height; // cm
    private double weight; // kg
    
    public Person(String birthName, String firstName, Gender gender,
                  LocalDate birthDate, String birthPlace) {
        this(birthName, firstName, gender, birthDate, birthPlace, null);
    }
    
    public Person(String birthName, String firstName, Gender gender,
                  LocalDate birthDate, String birthPlace, LocalDate deathDate) {
        this.birthName = birthName;
        this.currentName = birthName;
        this.firstName = firstName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.birthPlace = birthPlace;
        this.deathDate = deathDate;
    }
    
    public int getAge() {
        LocalDate endDate = (deathDate != null) ? deathDate : LocalDate.now();
        return Period.between(birthDate, endDate).getYears();
    }
    
    public void setCurrentName(String husbandName) {
        if (gender == Gender.FEMALE) {
            this.currentName = husbandName;
        }
    }
    
    // Getters
    public String getBirthName() { return birthName; }
    public String getCurrentName() { return currentName; }
    public String getFirstName() { return firstName; }
    public String getNickname() { return nickname; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getBirthPlace() { return birthPlace; }
    public LocalDate getDeathDate() { return deathDate; }
    public Gender getGender() { return gender; }
    public String getNationality() { return nationality; }
    public int getHeight() { return height; }
    public double getWeight() { return weight; }
    
    // Setters (modifiable fields only)
    public void setFirstName(String f) { this.firstName = f; }
    public void setNickname(String n) { this.nickname = n; }
    public void setNationality(String n) { this.nationality = n; }
    public void setHeight(int h) { this.height = h; }
    public void setWeight(double w) { this.weight = w; }
    
    public String getFullName() {
        return firstName + " " + currentName;
    }
    
    @Override
    public String toString() {
        return getFullName() + " (" + nationality + ", " + getAge() + " years old)";
    }
}