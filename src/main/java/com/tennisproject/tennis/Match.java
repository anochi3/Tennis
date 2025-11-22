package com.tennisproject.tennis;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Match {
    private Player player1;
    private Player player2;
    private Referee referee;
    private Player winner;
    private Player loser;
    private MatchCategory category;
    private MatchLevel level;
    private int setsRequired; // 2 or 3
    private int setsPlayer1;
    private int setsPlayer2;
    private Player initialServer;
    private List<TennisSet> sets;
    private List<Spectator> spectators;
    private boolean finished;
    private MatchStatistics stats;
    
    public Match(Player player1, Player player2, Referee referee, 
                 MatchCategory category, MatchLevel level) {
        this.player1 = player1;
        this.player2 = player2;
        this.referee = referee;
        this.category = category;
        this.level = level;
        this.sets = new ArrayList<>();
        this.spectators = new ArrayList<>();
        this.stats = new MatchStatistics();
        
        // Determine sets required (3 for men in Grand Slam, 2 otherwise)
        if (category == MatchCategory.MENS_SINGLES) {
            this.setsRequired = 3;
        } else {
            this.setsRequired = 2;
        }
        
        // Random initial server
        this.initialServer = new Random().nextBoolean() ? player1 : player2;
    }
    
    public void addSpectator(Spectator s) {
        spectators.add(s);
    }
    
    public void startManual(Scanner scanner) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║              MATCH START                   ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║ " + player1.getFullName());
        System.out.println("║        vs");
        System.out.println("║ " + player2.getFullName());
        System.out.println("║ Category: " + category);
        System.out.println("║ Level: " + level.getName());
        System.out.println("║ " + initialServer.getFullName() + " serves first");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        Player setServer = initialServer;
        
        while (winner == null) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("SET " + (sets.size() + 1) + " | Score: " + getMatchScore());
            System.out.println("═══════════════════════════════════════");
            
            boolean decidingSet = isDecidingSet();
            TennisSet set = new TennisSet(player1, player2, setServer, referee, decidingSet);
            
            Player setWinner = set.playManual(scanner);
            sets.add(set);
            
            addSet(setWinner);
            referee.announceSetEnd(setWinner.getFullName(), 
                set.getGamesPlayer1(), set.getGamesPlayer2(), getMatchScore());
            
            checkMatchEnd();
            
            // Next set: server is whoever didn't serve last game of previous set
            setServer = (set.getCurrentServer() == player1) ? player2 : player1;
        }
        
        endMatch();
    }
    
    public void startAutomatic(boolean showDetail) {
        if (showDetail) {
            System.out.println("\n[AUTO] Match: " + player1.getFullName() + " vs " 
                              + player2.getFullName());
            System.out.println("[AUTO] " + level.getName() + " | " + category);
        }
        
        Player setServer = initialServer;
        
        while (winner == null) {
            if (showDetail) {
                System.out.println("\n[AUTO] === SET " + (sets.size() + 1) 
                                  + " === Score: " + getMatchScore());
            }
            
            boolean decidingSet = isDecidingSet();
            TennisSet set = new TennisSet(player1, player2, setServer, referee, decidingSet);
            
            Player setWinner = set.playAutomatic(showDetail);
            sets.add(set);
            
            addSet(setWinner);
            
            if (showDetail) {
                referee.announceSetEnd(setWinner.getFullName(),
                    set.getGamesPlayer1(), set.getGamesPlayer2(), getMatchScore());
            }
            
            checkMatchEnd();
            setServer = (set.getCurrentServer() == player1) ? player2 : player1;
        }
        
        endMatch();
        
        if (showDetail) {
            System.out.println("\n[AUTO] Match finished: " + winner.getFullName() 
                              + " wins " + getMatchScore());
        }
    }
    
    private boolean isDecidingSet() {
        // Deciding set in Grand Slam (except US Open) has no tiebreak
        return (setsPlayer1 == setsRequired - 1 && setsPlayer2 == setsRequired - 1);
    }
    
    private void addSet(Player setWinner) {
        if (setWinner == player1) {
            setsPlayer1++;
        } else {
            setsPlayer2++;
        }
    }
    
    private void checkMatchEnd() {
        if (setsPlayer1 == setsRequired) {
            winner = player1;
            loser = player2;
        } else if (setsPlayer2 == setsRequired) {
            winner = player2;
            loser = player1;
        }
    }
    
    private void endMatch() {
        finished = true;
        referee.announceMatchEnd(winner.getFullName());
        
        winner.celebrateWin();
        loser.acknowledgeLoss();
        
        // Update player stats
        winner.getStats().addMatch(true);
        loser.getStats().addMatch(false);
        
        // Calculate match statistics
        calculateStatistics();
        
        // Spectators react
        for (Spectator s : spectators) {
            s.applaud();
        }
    }
    
    private void calculateStatistics() {
        int totalRallies = 0;
        int totalGames = 0;
        
        for (TennisSet set : sets) {
            totalGames += set.getGames().size();
            for (Game game : set.getGames()) {
                totalRallies += game.getRallies().size();
            }
        }
        
        stats.setNumberOfSets(sets.size());
        stats.setNumberOfGames(totalGames);
        stats.setNumberOfRallies(totalRallies);
    }
    
    public String getMatchScore() {
        StringBuilder sb = new StringBuilder();
        sb.append(setsPlayer1).append("-").append(setsPlayer2);
        sb.append(" (");
        for (int i = 0; i < sets.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(sets.get(i).getScore());
        }
        sb.append(")");
        return sb.toString();
    }
    
    // Getters
    public Player getPlayer1() { return player1; }
    public Player getPlayer2() { return player2; }
    public Player getWinner() { return winner; }
    public Player getLoser() { return loser; }
    public Referee getReferee() { return referee; }
    public MatchCategory getCategory() { return category; }
    public MatchLevel getLevel() { return level; }
    public List<TennisSet> getSets() { return sets; }
    public List<Spectator> getSpectators() { return spectators; }
    public boolean isFinished() { return finished; }
    public MatchStatistics getStats() { return stats; }
    public int getSetsRequired() { return setsRequired; }
    
    @Override
    public String toString() {
        String status = finished ? getMatchScore() : "Pending";
        return player1.getFullName() + " vs " + player2.getFullName() 
               + " [" + level.getName() + "] - " + status;
    }
}
