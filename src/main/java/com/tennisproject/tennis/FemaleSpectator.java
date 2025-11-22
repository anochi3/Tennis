package com.tennisproject.tennis;

import java.time.LocalDate;

public class FemaleSpectator extends StandardSpectator {
    private String glassesType;
    
    public FemaleSpectator(String lastName, String firstName, LocalDate birthDate, String place) {
        super(lastName, firstName, Gender.FEMALE, birthDate, place);
        this.glassesType = "Ray-Ban";
    }
    
    @Override
    public String getDistinctiveItem() { return "Glasses " + glassesType; }
    
    @Override
    public void changeDistinctiveItem(String newType) {
        System.out.println(getFullName() + " shows off their new " + newType + " glasses");
        this.glassesType = newType;
    }
}