package com.tennisproject.tennis;

public class PlayerStatistics {
    private int matchesPlayed = 0;
    private int matchesWon = 0;
    private int tournamentsPlayed = 0;
    private double totalEarnings = 0;
    private int aces = 0;
    private int doubleFaults = 0;
    private int firstServes = 0;
    private int secondServes = 0;
    private int breakPoints = 0;
    private int breakPointsWon = 0;
    private int pointsWon = 0;
    private int gamesWon = 0;
    private int setsWon = 0;
    
    public void addMatch(boolean won) {
        matchesPlayed++;
        if (won) matchesWon++;
    }
    
    public void addAce() { aces++; }
    public void addDoubleFault() { doubleFaults++; }
    public void addFirstServe() { firstServes++; }
    public void addSecondServe() { secondServes++; }
    public void addBreakPoint(boolean won) {
        breakPoints++;
        if (won) breakPointsWon++;
    }
    public void addPoint() { pointsWon++; }
    public void addGame() { gamesWon++; }
    public void addSet() { setsWon++; }
    public void addTournament() { tournamentsPlayed++; }
    public void addEarnings(double amount) { totalEarnings += amount; }
    
    // Getters
    public int getMatchesPlayed() { return matchesPlayed; }
    public int getMatchesWon() { return matchesWon; }
    public int getTournamentsPlayed() { return tournamentsPlayed; }
    public double getTotalEarnings() { return totalEarnings; }
    public int getAces() { return aces; }
    public int getDoubleFaults() { return doubleFaults; }
    public int getFirstServes() { return firstServes; }
    public int getSecondServes() { return secondServes; }
    public int getBreakPoints() { return breakPoints; }
    public int getBreakPointsWon() { return breakPointsWon; }
    public int getPointsWon() { return pointsWon; }
    
    @Override
    public String toString() {
        return String.format(
            "Matches: %d/%d | Sets: %d | Games: %d | Points: %d | Aces: %d | DF: %d | Earnings: $%.0f",
            matchesWon, matchesPlayed, setsWon, gamesWon, pointsWon, aces, doubleFaults, totalEarnings
        );
    }
}