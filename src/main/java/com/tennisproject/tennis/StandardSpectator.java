package com.tennisproject.tennis;

import java.time.LocalDate;

public abstract class StandardSpectator extends Person implements Spectator {
    protected String stand;
    protected int seatNumber;
    protected double ticketPrice;
    
    public StandardSpectator(String lastName, String firstName, Gender gender,
                             LocalDate birthDate, String birthPlace) {
        super(lastName, firstName, gender, birthDate, birthPlace);
    }
    
    @Override
    public String getStand() { return stand; }
    @Override
    public int getSeatNumber() { return seatNumber; }
    @Override
    public double getTicketPrice() { return ticketPrice; }
    
    public void setSeat(String stand, int number, double price) {
        this.stand = stand;
        this.seatNumber = number;
        this.ticketPrice = price;
    }
    
    @Override
    public void applaud() { System.out.println(getFullName() + " applauds!"); }
    @Override
    public void cheer() { System.out.println(getFullName() + " cheers!"); }
    @Override
    public void boo() { System.out.println(getFullName() + " boos!"); }
    @Override
    public void sleep() { System.out.println(getFullName() + " falls asleep... Zzz"); }
    
    public abstract String getDistinctiveItem();
    public abstract void changeDistinctiveItem(String newItem);
}