// ============================================================
// FILE: Referee.java
// ============================================================
package com.tennisproject.tennis;

import java.time.LocalDate;
import java.util.Random;

public class Referee extends Person {
    private boolean microphoneOn;
    private int mood; // 0-100, affects decisions
    private Random random;
    
    public Referee(String lastName, String firstName, Gender gender, 
                   LocalDate birthDate, String birthPlace) {
        super(lastName, firstName, gender, birthDate, birthPlace);
        this.microphoneOn = true;
        this.random = new Random();
        this.mood = 50 + random.nextInt(51); // 50-100
    }
    
    // Announcement methods
    public void announceGameScore(String serverScore, String receiverScore, 
                                  String serverName) {
        if (microphoneOn) {
            if (serverScore.equals("40") && receiverScore.equals("40")) {
                System.out.println("[REFEREE] Deuce!");
            } else if (serverScore.equals("AD")) {
                System.out.println("[REFEREE] Advantage " + serverName);
            } else if (receiverScore.equals("AD")) {
                System.out.println("[REFEREE] Advantage receiver");
            } else {
                System.out.println("[REFEREE] " + serverScore + " - " + receiverScore);
            }
        }
    }
    
    public void announceGameEnd(String winnerName, int scoreP1, int scoreP2) {
        if (microphoneOn) {
            System.out.println("[REFEREE] Game " + winnerName + "! Score: " 
                               + scoreP1 + " - " + scoreP2);
        }
    }
    
    public void announceSetEnd(String winnerName, int setScoreP1, int setScoreP2,
                               String matchScore) {
        if (microphoneOn) {
            System.out.println("[REFEREE] Set " + winnerName + "! " 
                               + setScoreP1 + " - " + setScoreP2);
            System.out.println("[REFEREE] Match score: " + matchScore);
        }
    }
    
    public void announceMatchEnd(String winnerName) {
        if (microphoneOn) {
            System.out.println("[REFEREE] Game, Set and Match " + winnerName + "!");
        }
    }
    
    public void announceFault() {
        if (microphoneOn) {
            System.out.println("[REFEREE] Fault!");
        }
    }
    
    public void announceDoubleFault() {
        if (microphoneOn) {
            System.out.println("[REFEREE] Double fault!");
        }
    }
    
    public void announceLet() {
        if (microphoneOn) {
            System.out.println("[REFEREE] Let! First serve.");
        }
    }
    
    public void announceAce() {
        if (microphoneOn) {
            System.out.println("[REFEREE] Ace!");
        }
    }
    
    /**
     * Resolves a dispute between players
     * @param caller The player calling the referee
     * @param reason Reason for the dispute
     * @param callerReputation 0-100 reputation score
     * @return true if decision favors the caller
     */
    public boolean resolveDispute(Player caller, String reason, int callerReputation) {
        System.out.println("[REFEREE] " + getFullName() + " examines the dispute: " + reason);
        
        // Decision based on mood (40%) and player reputation (60%)
        int decisionScore = (int)(mood * 0.4 + callerReputation * 0.6);
        int threshold = 40 + random.nextInt(30); // 40-70 threshold
        
        boolean favorable = decisionScore >= threshold;
        
        if (favorable) {
            System.out.println("[REFEREE] Decision in favor of " + caller.getFullName());
        } else {
            System.out.println("[REFEREE] Decision against " + caller.getFullName());
        }
        
        // Mood changes slightly after each decision
        mood = Math.max(20, Math.min(100, mood + random.nextInt(21) - 10));
        
        return favorable;
    }
    
    public void announceChangeover() {
        if (microphoneOn) {
            System.out.println("[REFEREE] Changeover.");
        }
    }
    
    // Getters & Setters
    public boolean isMicrophoneOn() { return microphoneOn; }
    public void setMicrophoneOn(boolean on) { this.microphoneOn = on; }
    public int getMood() { return mood; }
    
    @Override
    public String toString() {
        return "Referee: " + super.toString();
    }
}