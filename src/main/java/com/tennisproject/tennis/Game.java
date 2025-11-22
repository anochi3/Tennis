package com.tennisproject.tennis;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private Player server;
    private Player receiver;
    private Player winner;
    private int serverPoints; // Internal: 0,1,2,3 = 0,15,30,40
    private int receiverPoints;
    private boolean serverAdvantage;
    private boolean receiverAdvantage;
    private boolean tiebreak;
    private int tiebreakServerPoints;
    private int tiebreakReceiverPoints;
    private List<Rally> rallies;
    private Referee referee;
    
    private static final String[] SCORE_LABELS = {"0", "15", "30", "40"};
    
    public Game(Player server, Player receiver, Referee referee, boolean tiebreak) {
        this.server = server;
        this.receiver = receiver;
        this.referee = referee;
        this.tiebreak = tiebreak;
        this.rallies = new ArrayList<>();
        this.serverPoints = 0;
        this.receiverPoints = 0;
    }
    
    public Player playManual(Scanner scanner) {
        if (tiebreak) {
            return playTiebreakManual(scanner);
        }
        
        while (winner == null) {
            Rally rally = new Rally(server, receiver);
            Player pointWinner = rally.playManual(scanner, referee);
            rallies.add(rally);
            
            addPoint(pointWinner);
            announceScore();
        }
        
        winner.getStats().addGame();
        return winner;
    }
    
    public Player playAutomatic(boolean showDetail) {
        if (tiebreak) {
            return playTiebreakAutomatic(showDetail);
        }
        
        while (winner == null) {
            Rally rally = new Rally(server, receiver);
            Player pointWinner = rally.playAutomatic(referee, showDetail);
            rallies.add(rally);
            
            addPoint(pointWinner);
            if (showDetail) announceScore();
        }
        
        winner.getStats().addGame();
        return winner;
    }
    
    private void addPoint(Player pointWinner) {
        if (pointWinner == server) {
            if (receiverAdvantage) {
                receiverAdvantage = false; // Back to deuce
            } else if (serverPoints == 3 && receiverPoints < 3) {
                winner = server; // Win at 40-x
            } else if (serverPoints == 3 && receiverPoints == 3) {
                if (serverAdvantage) {
                    winner = server; // Win with advantage
                } else {
                    serverAdvantage = true;
                }
            } else {
                serverPoints++;
            }
        } else {
            if (serverAdvantage) {
                serverAdvantage = false; // Back to deuce
            } else if (receiverPoints == 3 && serverPoints < 3) {
                winner = receiver;
            } else if (receiverPoints == 3 && serverPoints == 3) {
                if (receiverAdvantage) {
                    winner = receiver;
                } else {
                    receiverAdvantage = true;
                }
            } else {
                receiverPoints++;
            }
        }
    }
    
    private void announceScore() {
        if (winner == null) {
            String scoreS = serverAdvantage ? "AD" : SCORE_LABELS[serverPoints];
            String scoreR = receiverAdvantage ? "AD" : SCORE_LABELS[receiverPoints];
            referee.announceGameScore(scoreS, scoreR, server.getFullName());
        }
    }
    
    // Tiebreak methods
    private Player playTiebreakManual(Scanner scanner) {
        Player currentServer = server;
        int pointsPlayed = 0;
        
        while (winner == null) {
            Rally rally = new Rally(currentServer, 
                currentServer == server ? receiver : server);
            Player ptWinner = rally.playManual(scanner, referee);
            rallies.add(rally);
            
            if (ptWinner == server) tiebreakServerPoints++;
            else tiebreakReceiverPoints++;
            
            System.out.println("[TIEBREAK] " + tiebreakServerPoints + " - " + tiebreakReceiverPoints);
            
            checkTiebreakEnd();
            
            pointsPlayed++;
            // Change server: after 1st point, then every 2 points
            if (pointsPlayed == 1 || (pointsPlayed > 1 && (pointsPlayed - 1) % 2 == 0)) {
                currentServer = (currentServer == server) ? receiver : server;
            }
        }
        
        winner.getStats().addGame();
        return winner;
    }
    
    private Player playTiebreakAutomatic(boolean showDetail) {
        Player currentServer = server;
        int pointsPlayed = 0;
        
        while (winner == null) {
            Rally rally = new Rally(currentServer,
                currentServer == server ? receiver : server);
            Player ptWinner = rally.playAutomatic(referee, showDetail);
            rallies.add(rally);
            
            if (ptWinner == server) tiebreakServerPoints++;
            else tiebreakReceiverPoints++;
            
            if (showDetail) {
                System.out.println("[TIEBREAK] " + tiebreakServerPoints 
                                   + " - " + tiebreakReceiverPoints);
            }
            
            checkTiebreakEnd();
            
            pointsPlayed++;
            if (pointsPlayed == 1 || (pointsPlayed > 1 && (pointsPlayed - 1) % 2 == 0)) {
                currentServer = (currentServer == server) ? receiver : server;
            }
        }
        
        winner.getStats().addGame();
        return winner;
    }
    
    private void checkTiebreakEnd() {
        if (tiebreakServerPoints >= 7 && tiebreakServerPoints - tiebreakReceiverPoints >= 2) {
            winner = server;
        } else if (tiebreakReceiverPoints >= 7 && tiebreakReceiverPoints - tiebreakServerPoints >= 2) {
            winner = receiver;
        }
    }
    
    // Getters
    public Player getWinner() { return winner; }
    public Player getServer() { return server; }
    public List<Rally> getRallies() { return rallies; }
    public String getServerScore() { return SCORE_LABELS[serverPoints]; }
    public String getReceiverScore() { return SCORE_LABELS[receiverPoints]; }
}