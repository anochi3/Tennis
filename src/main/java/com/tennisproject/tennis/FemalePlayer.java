package com.tennisproject.tennis;

import java.time.LocalDate;

public class FemalePlayer extends Player {
    private String skirtColor;
    
    public FemalePlayer(String lastName, String firstName, LocalDate birthDate,
                        String birthPlace, PlayingHand hand) {
        super(lastName, firstName, Gender.FEMALE, birthDate, birthPlace, hand);
        this.skirtColor = "White";
    }
    
    @Override
    public String getClothing() {
        return "Skirt " + skirtColor;
    }
    
    @Override
    public void changeClothing(String newColor) {
        System.out.println(getFullName() + " announces: I'm changing my skirt to " 
                           + newColor + "!");
        this.skirtColor = newColor;
    }
    
    public String getSkirtColor() { return skirtColor; }
}