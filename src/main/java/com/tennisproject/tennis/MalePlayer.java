package com.tennisproject.tennis;

import java.time.LocalDate;

public class MalePlayer extends Player {
    private String shortColor;
    
    public MalePlayer(String lastName, String firstName, LocalDate birthDate,
                      String birthPlace, PlayingHand hand) {
        super(lastName, firstName, Gender.MALE, birthDate, birthPlace, hand);
        this.shortColor = "White";
    }
    
    @Override
    public String getClothing() {
        return "Shorts " + shortColor;
    }
    
    @Override
    public void changeClothing(String newColor) {
        System.out.println(getFullName() + " announces: I'm changing my shorts to " 
                           + newColor + "!");
        this.shortColor = newColor;
    }
    
    public String getShortColor() { return shortColor; }
}