package com.tennisproject.tennis;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class TennisSet {
    private Player player1;
    private Player player2;
    private Player winner;
    private int gamesPlayer1;
    private int gamesPlayer2;
    private Player currentServer;
    private List<Game> games;
    private Referee referee;
    private boolean decidingSet; // No tiebreak in deciding set (Grand Slam except US Open)
    
    public TennisSet(Player player1, Player player2, Player firstServer, 
                     Referee referee, boolean decidingSet) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentServer = firstServer;
        this.referee = referee;
        this.decidingSet = decidingSet;
        this.games = new ArrayList<>();
        this.gamesPlayer1 = 0;
        this.gamesPlayer2 = 0;
    }
    
    public Player playManual(Scanner scanner) {
        while (winner == null) {
            System.out.println("\n=== Game " + (games.size() + 1) + " | " 
                              + currentServer.getFullName() + " to serve ===");
            System.out.println("Set Score: " + gamesPlayer1 + " - " + gamesPlayer2);
            
            boolean tiebreak = (gamesPlayer1 == 6 && gamesPlayer2 == 6 && !decidingSet);
            
            Game game = new Game(currentServer, 
                currentServer == player1 ? player2 : player1, referee, tiebreak);
            
            if (tiebreak) {
                System.out.println("*** TIEBREAK ***");
            }
            
            Player gameWinner = game.playManual(scanner);
            games.add(game);
            
            addGame(gameWinner);
            referee.announceGameEnd(gameWinner.getFullName(), gamesPlayer1, gamesPlayer2);
            
            checkSetEnd();
            
            if (winner == null) {
                switchServer();
            }
        }
        
        winner.getStats().addSet();
        return winner;
    }
    
    public Player playAutomatic(boolean showDetail) {
        while (winner == null) {
            if (showDetail) {
                System.out.println("\n--- Game " + (games.size() + 1) + " | " 
                                  + currentServer.getFullName() + " to serve ---");
            }
            
            boolean tiebreak = (gamesPlayer1 == 6 && gamesPlayer2 == 6 && !decidingSet);
            
            Game game = new Game(currentServer,
                currentServer == player1 ? player2 : player1, referee, tiebreak);
            
            if (tiebreak && showDetail) {
                System.out.println("*** TIEBREAK ***");
            }
            
            Player gameWinner = game.playAutomatic(showDetail);
            games.add(game);
            
            addGame(gameWinner);
            
            if (showDetail) {
                referee.announceGameEnd(gameWinner.getFullName(), gamesPlayer1, gamesPlayer2);
            }
            
            checkSetEnd();
            
            if (winner == null) {
                switchServer();
            }
        }
        
        winner.getStats().addSet();
        return winner;
    }
    
    private void addGame(Player gameWinner) {
        if (gameWinner == player1) {
            gamesPlayer1++;
        } else {
            gamesPlayer2++;
        }
    }
    
    private void checkSetEnd() {
        // Normal win: 6 games with 2 game lead
        if (gamesPlayer1 >= 6 && gamesPlayer1 - gamesPlayer2 >= 2) {
            winner = player1;
        } else if (gamesPlayer2 >= 6 && gamesPlayer2 - gamesPlayer1 >= 2) {
            winner = player2;
        }
        // Tiebreak win: 7-6
        else if (gamesPlayer1 == 7 && gamesPlayer2 == 6) {
            winner = player1;
        } else if (gamesPlayer2 == 7 && gamesPlayer1 == 6) {
            winner = player2;
        }
    }
    
    private void switchServer() {
        currentServer = (currentServer == player1) ? player2 : player1;
    }
    
    // Getters
    public Player getWinner() { return winner; }
    public int getGamesPlayer1() { return gamesPlayer1; }
    public int getGamesPlayer2() { return gamesPlayer2; }
    public List<Game> getGames() { return games; }
    public Player getCurrentServer() { return currentServer; }
    
    public String getScore() {
        return gamesPlayer1 + "-" + gamesPlayer2;
    }
}

