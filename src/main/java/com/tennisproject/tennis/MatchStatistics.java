package com.tennisproject.tennis;

public class MatchStatistics {
    private int numberOfSets;
    private int numberOfGames;
    private int numberOfRallies;
    private int acesP1, acesP2;
    private int doubleFaultsP1, doubleFaultsP2;
    private int firstServesP1, firstServesP2;
    private int breakPointsP1, breakPointsP2;
    private int breakPointsWonP1, breakPointsWonP2;
    private double avgServeSpeedP1, avgServeSpeedP2;
    
    // Setters
    public void setNumberOfSets(int n) { numberOfSets = n; }
    public void setNumberOfGames(int n) { numberOfGames = n; }
    public void setNumberOfRallies(int n) { numberOfRallies = n; }
    
    // Getters
    public int getNumberOfSets() { return numberOfSets; }
    public int getNumberOfGames() { return numberOfGames; }
    public int getNumberOfRallies() { return numberOfRallies; }
    
    @Override
    public String toString() {
        return String.format("Sets: %d | Games: %d | Rallies: %d", 
                            numberOfSets, numberOfGames, numberOfRallies);
    }
}