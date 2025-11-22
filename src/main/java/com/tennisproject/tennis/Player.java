package com.tennisproject.tennis;

import java.time.LocalDate;
import java.util.Random;

public abstract class Player extends Person implements Spectator {
    private static int rankingCounter = 1;
    
    protected PlayingHand hand;
    protected String sponsor;
    protected int ranking;
    protected String coach;
    protected PlayerStatistics stats;
    
    // Spectator attributes (for Part 3 - player can be spectator)
    private String stand;
    private int seatNumber;
    private double ticketPrice;
    
    public Player(String lastName, String firstName, Gender gender, LocalDate birthDate,
                  String birthPlace, PlayingHand hand) {
        super(lastName, firstName, gender, birthDate, birthPlace);
        this.hand = hand;
        this.ranking = rankingCounter++;
        this.stats = new PlayerStatistics();
    }
    
    // Abstract methods for clothing distinction
    public abstract String getClothing();
    public abstract void changeClothing(String newColor);
    
    // Tennis actions
    public void serve() {
        System.out.println(getFullName() + " serves the ball.");
    }
    
    public void returnServe() {
        System.out.println(getFullName() + " returns the serve.");
    }
    
    public void hitBack() {
        System.out.println(getFullName() + " hits the ball back.");
    }
    
    public void callReferee(String reason) {
        System.out.println(getFullName() + " calls the referee: " + reason);
    }
    
    public void encourage() {
        System.out.println(getFullName() + ": COME ON!");
    }
    
    public void drink() {
        System.out.println(getFullName() + " drinks water.");
    }
    
    public void celebrateWin() {
        System.out.println(getFullName() + ": YES! I WON!");
    }
    
    public void acknowledgeLoss() {
        System.out.println(getFullName() + ": ... Well played to my opponent.");
    }
    
    // Spectator interface implementation
    @Override
    public String getStand() { return stand; }
    @Override
    public int getSeatNumber() { return seatNumber; }
    @Override
    public double getTicketPrice() { return ticketPrice; }
    
    public void setSpectatorSeat(String stand, int number, double price) {
        this.stand = stand;
        this.seatNumber = number;
        this.ticketPrice = price;
    }
    
    @Override
    public void applaud() {
        System.out.println(getFullName() + " (spectator) applauds!");
    }
    @Override
    public void cheer() {
        System.out.println(getFullName() + " (spectator) cheers excitedly!");
    }
    @Override
    public void boo() {
        System.out.println(getFullName() + " (spectator) boos!");
    }
    @Override
    public void sleep() {
        System.out.println(getFullName() + " (spectator) falls asleep...");
    }
    
    // Getters & Setters
    public PlayingHand getHand() { return hand; }
    public String getSponsor() { return sponsor; }
    public int getRanking() { return ranking; }
    public String getCoach() { return coach; }
    public PlayerStatistics getStats() { return stats; }
    
    public void setSponsor(String s) { this.sponsor = s; }
    public void setRanking(int r) { this.ranking = r; }
    public void setCoach(String c) { this.coach = c; }
    
    public int getSetsRequired() {
        return (getGender() == Gender.MALE) ? 3 : 2;
    }
    
    @Override
    public String toString() {
        return super.toString() + " [#" + ranking + " " + hand + "]";
    }
}