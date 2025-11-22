package com.tennisproject.tennis;

import java.time.LocalDate;

public class MaleSpectator extends StandardSpectator {
    private String shirtColor;
    
    public MaleSpectator(String lastName, String firstName, LocalDate birthDate, String place) {
        super(lastName, firstName, Gender.MALE, birthDate, place);
        this.shirtColor = "White";
    }
    
    @Override
    public String getDistinctiveItem() { return "Shirt " + shirtColor; }
    
    @Override
    public void changeDistinctiveItem(String newColor) {
        System.out.println(getFullName() + " shows off their new " + newColor + " shirt");
        this.shirtColor = newColor;
    }
}