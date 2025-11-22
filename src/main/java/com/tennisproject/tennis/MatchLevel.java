package com.tennisproject.tennis;

public enum MatchLevel {
    FIRST_ROUND("1st Round", 10),
    SECOND_ROUND("2nd Round", 45),
    THIRD_ROUND("3rd Round", 90),
    ROUND_OF_16("Round of 16", 180),
    QUARTER_FINAL("Quarter Final", 360),
    SEMI_FINAL("Semi Final", 720),
    FINAL("Final", 1200),
    FRIENDLY("Friendly Match", 0);
    
    private final String name;
    private final int points;
    
    MatchLevel(String name, int points) {
        this.name = name;
        this.points = points;
    }
    public String getName() { return name; }
    public int getPoints() { return points; }
}