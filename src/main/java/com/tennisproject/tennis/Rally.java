package com.tennisproject.tennis;

import java.util.Random;
import java.util.Scanner;

public class Rally {
    private Player server;
    private Player receiver;
    private Player winner;
    private int shotCount;
    private int serveSpeed; // km/h
    private boolean firstServe;
    private ServiceResult serviceResult;
    private Random random;
    
    public Rally(Player server, Player receiver) {
        this.server = server;
        this.receiver = receiver;
        this.firstServe = true;
        this.random = new Random();
        this.shotCount = 0;
    }
    
    /**
     * Play rally in manual mode (keyboard input)
     */
    public Player playManual(Scanner scanner, Referee referee) {
        System.out.println("\n" + server.getFullName() + " to serve.");
        
        while (winner == null) {
            System.out.println(firstServe ? "[First serve]" : "[Second serve]");
            System.out.print("Result (1=Good, 2=Fault, 3=Let, 4=Ace): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again.");
                continue;
            }
            
            switch (choice) {
                case 1: // Good serve
                    serviceResult = ServiceResult.GOOD;
                    serveSpeed = 150 + random.nextInt(80);
                    server.getStats().addFirstServe();
                    playRallyManual(scanner);
                    break;
                    
                case 2: // Fault
                    serviceResult = ServiceResult.FAULT;
                    referee.announceFault();
                    if (firstServe) {
                        firstServe = false;
                        server.getStats().addSecondServe();
                    } else {
                        serviceResult = ServiceResult.DOUBLE_FAULT;
                        referee.announceDoubleFault();
                        server.getStats().addDoubleFault();
                        winner = receiver;
                    }
                    break;
                    
                case 3: // Let
                    serviceResult = ServiceResult.LET;
                    referee.announceLet();
                    firstServe = true; // Replay first serve
                    break;
                    
                case 4: // Ace
                    serviceResult = ServiceResult.ACE;
                    serveSpeed = 180 + random.nextInt(50);
                    referee.announceAce();
                    server.getStats().addAce();
                    winner = server;
                    break;
                    
                default:
                    System.out.println("Invalid choice.");
            }
        }
        
        shotCount = Math.max(1, shotCount);
        winner.getStats().addPoint();
        return winner;
    }
    
    private void playRallyManual(Scanner scanner) {
        Player current = receiver; // Receiver returns first
        shotCount = 1; // Service counts
        
        while (winner == null) {
            System.out.print(current.getFullName() + " - (1=Winner, 2=Continue, 3=Error): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }
            
            shotCount++;
            
            switch (choice) {
                case 1: // Winner shot
                    winner = current;
                    System.out.println(current.getFullName() + " hits a winner!");
                    break;
                case 2: // Continue
                    current = (current == server) ? receiver : server;
                    break;
                case 3: // Error
                    winner = (current == server) ? receiver : server;
                    System.out.println(current.getFullName() + " makes an error.");
                    break;
                default:
                    shotCount--;
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    /**
     * Play rally in automatic mode
     */
    public Player playAutomatic(Referee referee, boolean showDetail) {
        if (showDetail) {
            System.out.println(server.getFullName() + " to serve.");
        }
        
        // Simulate service
        int serviceRoll = random.nextInt(100);
        
        if (serviceRoll < 5) { // 5% ace
            serviceResult = ServiceResult.ACE;
            serveSpeed = 180 + random.nextInt(50);
            if (showDetail) referee.announceAce();
            server.getStats().addAce();
            winner = server;
        } else if (serviceRoll < 15) { // 10% double fault
            serviceResult = ServiceResult.DOUBLE_FAULT;
            if (showDetail) referee.announceDoubleFault();
            server.getStats().addDoubleFault();
            winner = receiver;
        } else if (serviceRoll < 20) { // 5% let
            serviceResult = ServiceResult.LET;
            if (showDetail) referee.announceLet();
            return playAutomatic(referee, showDetail); // Replay
        } else if (serviceRoll < 30 && firstServe) { // 10% first serve fault
            serviceResult = ServiceResult.FAULT;
            if (showDetail) referee.announceFault();
            server.getStats().addSecondServe();
            firstServe = false;
            return playAutomatic(referee, showDetail);
        } else {
            serviceResult = ServiceResult.GOOD;
            serveSpeed = 150 + random.nextInt(80);
            server.getStats().addFirstServe();
            
            // Simulate rally
            simulateRally(showDetail);
        }
        
        shotCount = Math.max(1, shotCount);
        winner.getStats().addPoint();
        return winner;
    }
    
    private void simulateRally(boolean showDetail) {
        Player current = receiver;
        shotCount = 1;
        
        while (winner == null) {
            shotCount++;
            
            // 30% chance to end the point
            if (random.nextInt(100) < 30) {
                // 60% chance current player wins the point
                if (random.nextInt(100) < 60) {
                    winner = current;
                    if (showDetail) {
                        System.out.println("  " + current.getFullName() + " - winner!");
                    }
                } else {
                    winner = (current == server) ? receiver : server;
                    if (showDetail) {
                        System.out.println("  " + current.getFullName() + " - error!");
                    }
                }
            } else {
                current = (current == server) ? receiver : server;
            }
        }
    }
    
    // Getters
    public Player getServer() { return server; }
    public Player getReceiver() { return receiver; }
    public Player getWinner() { return winner; }
    public int getShotCount() { return shotCount; }
    public int getServeSpeed() { return serveSpeed; }
    public ServiceResult getServiceResult() { return serviceResult; }
}