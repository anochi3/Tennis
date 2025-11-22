package com.tennisproject.tennis;


import tennis.exceptions.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class TennisApplication {
    private Scanner scanner;
    private List<Player> allPlayers;
    private List<Referee> allReferees;
    private List<StandardSpectator> allSpectators;
    private Tournament currentTournament;
    private Random random;
    
    public TennisApplication() {
        scanner = new Scanner(System.in);
        allPlayers = new ArrayList<>();
        allReferees = new ArrayList<>();
        allSpectators = new ArrayList<>();
        random = new Random();
    }
    
    public void start() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║       TENNIS TOURNAMENT MANAGEMENT - GRAND SLAM║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        boolean running = true;
        while (running) {
            try {
                running = displayMainMenu();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
        
        System.out.println("\nThank you for using the application. Goodbye!");
        scanner.close();
    }
    
    private boolean displayMainMenu() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("              MAIN MENU");
        System.out.println("═══════════════════════════════════════");
        System.out.println("1. Character Management");
        System.out.println("2. Tournament Management");
        System.out.println("3. Play a Friendly Match");
        System.out.println("4. View Statistics");
        System.out.println("0. Quit");
        System.out.print("\nYour choice: ");
        
        int choice = readInteger();
        
        switch (choice) {
            case 1: characterMenu(); break;
            case 2: tournamentMenu(); break;
            case 3: playFriendlyMatch(); break;
            case 4: statisticsMenu(); break;
            case 0: return false;
            default: System.out.println("Invalid choice.");
        }
        return true;
    }
    
    // ==================== CHARACTER MENU ====================
    private void characterMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- CHARACTER MANAGEMENT ---");
            System.out.println("1. Create a player manually");
            System.out.println("2. Create a referee manually");
            System.out.println("3. Create a spectator manually");
            System.out.println("4. Generate characters automatically");
            System.out.println("5. List all players");
            System.out.println("6. List all referees");
            System.out.println("7. Search for a player");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            
            int choice = readInteger();
            
            try {
                switch (choice) {
                    case 1: createPlayerManually(); break;
                    case 2: createRefereeManually(); break;
                    case 3: createSpectatorManually(); break;
                    case 4: generateCharactersAutomatically(); break;
                    case 5: listPlayers(); break;
                    case 6: listReferees(); break;
                    case 7: searchPlayer(); break;
                    case 0: back = true; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (TennisException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void createPlayerManually() throws TennisException {
        System.out.println("\n--- CREATE A PLAYER ---");
        
        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();
        if (lastName.isEmpty()) throw new InvalidDataException("last name", "cannot be empty");
        
        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();
        if (firstName.isEmpty()) throw new InvalidDataException("first name", "cannot be empty");
        
        System.out.print("Gender (M/F): ");
        String genderStr = scanner.nextLine().trim().toUpperCase();
        Gender gender;
        if (genderStr.equals("M")) gender = Gender.MALE;
        else if (genderStr.equals("F")) gender = Gender.FEMALE;
        else throw new InvalidDataException("gender", "must be M or F");
        
        System.out.print("Birth date (DD/MM/YYYY): ");
        LocalDate birthDate = readDate();
        
        System.out.print("Birth place: ");
        String birthPlace = scanner.nextLine().trim();
        
        System.out.print("Playing hand (R=Right, L=Left): ");
        String handStr = scanner.nextLine().trim().toUpperCase();
        PlayingHand hand = handStr.equals("L") ? PlayingHand.LEFT_HANDED : PlayingHand.RIGHT_HANDED;
        
        System.out.print("Nationality: ");
        String nationality = scanner.nextLine().trim();
        
        Player player;
        if (gender == Gender.MALE) {
            player = new MalePlayer(lastName, firstName, birthDate, birthPlace, hand);
        } else {
            player = new FemalePlayer(lastName, firstName, birthDate, birthPlace, hand);
        }
        player.setNationality(nationality);
        
        allPlayers.add(player);
        System.out.println("Player created successfully: " + player);
    }
    
    private void createRefereeManually() throws TennisException {
        System.out.println("\n--- CREATE A REFEREE ---");
        
        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Gender (M/F): ");
        Gender gender = scanner.nextLine().trim().toUpperCase().equals("F") ? 
                        Gender.FEMALE : Gender.MALE;
        System.out.print("Birth date (DD/MM/YYYY): ");
        LocalDate date = readDate();
        System.out.print("Birth place: ");
        String place = scanner.nextLine().trim();
        
        Referee ref = new Referee(lastName, firstName, gender, date, place);
        allReferees.add(ref);
        System.out.println("Referee created: " + ref);
    }
    
    private void createSpectatorManually() throws TennisException {
        System.out.println("\n--- CREATE A SPECTATOR ---");
        
        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Gender (M/F): ");
        String genderStr = scanner.nextLine().trim().toUpperCase();
        System.out.print("Birth date (DD/MM/YYYY): ");
        LocalDate date = readDate();
        System.out.print("Birth place: ");
        String place = scanner.nextLine().trim();
        
        StandardSpectator spec;
        if (genderStr.equals("F")) {
            spec = new FemaleSpectator(lastName, firstName, date, place);
        } else {
            spec = new MaleSpectator(lastName, firstName, date, place);
        }
        
        allSpectators.add(spec);
        System.out.println("Spectator created: " + spec.getFullName());
    }
    
    private void generateCharactersAutomatically() {
        System.out.print("Number of players to generate: ");
        int numPlayers = readInteger();
        System.out.print("Number of referees to generate: ");
        int numReferees = readInteger();
        System.out.print("Number of spectators to generate: ");
        int numSpectators = readInteger();
        
        for (int i = 0; i < numPlayers; i++) {
            Gender g = random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
            Player p = createRandomPlayer(g);
            allPlayers.add(p);
        }
        
        for (int i = 0; i < numReferees; i++) {
            allReferees.add(createRandomReferee());
        }
        
        for (int i = 0; i < numSpectators; i++) {
            allSpectators.add(createRandomSpectator());
        }
        
        System.out.println("Generation complete!");
        System.out.println("Total players: " + allPlayers.size());
        System.out.println("Total referees: " + allReferees.size());
        System.out.println("Total spectators: " + allSpectators.size());
    }
    
    // Helper generation methods
    private static final String[] MALE_NAMES = {"Roger", "Rafael", "Novak", "Andy", "Carlos", 
        "Alexander", "Daniil", "Stefanos", "Jannik", "Holger"};
    private static final String[] FEMALE_NAMES = {"Serena", "Iga", "Aryna", "Coco", "Emma",
        "Jessica", "Naomi", "Caroline", "Maria", "Simona"};
    private static final String[] LAST_NAMES = {"Smith", "Johnson", "Williams", "Brown", "Jones",
        "Garcia", "Miller", "Davis", "Wilson", "Moore"};
    
    private Player createRandomPlayer(Gender gender) {
        String firstName = gender == Gender.MALE ? 
            MALE_NAMES[random.nextInt(MALE_NAMES.length)] :
            FEMALE_NAMES[random.nextInt(FEMALE_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate birthDate = LocalDate.of(1990 + random.nextInt(15), 
                                           1 + random.nextInt(12), 
                                           1 + random.nextInt(28));
        PlayingHand hand = random.nextInt(10) < 8 ? PlayingHand.RIGHT_HANDED : PlayingHand.LEFT_HANDED;
        
        if (gender == Gender.MALE) {
            return new MalePlayer(lastName, firstName, birthDate, "Paris", hand);
        } else {
            return new FemalePlayer(lastName, firstName, birthDate, "Paris", hand);
        }
    }
    
    private Referee createRandomReferee() {
        String firstName = random.nextBoolean() ? 
            MALE_NAMES[random.nextInt(MALE_NAMES.length)] :
            FEMALE_NAMES[random.nextInt(FEMALE_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        Gender gender = random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
        LocalDate birthDate = LocalDate.of(1970 + random.nextInt(20),
                                           1 + random.nextInt(12),
                                           1 + random.nextInt(28));
        return new Referee(lastName, firstName, gender, birthDate, "Paris");
    }
    
    private StandardSpectator createRandomSpectator() {
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate birthDate = LocalDate.of(1960 + random.nextInt(50),
                                           1 + random.nextInt(12),
                                           1 + random.nextInt(28));
        if (random.nextBoolean()) {
            return new MaleSpectator(lastName, MALE_NAMES[random.nextInt(MALE_NAMES.length)], 
                                     birthDate, "Paris");
        } else {
            return new FemaleSpectator(lastName, FEMALE_NAMES[random.nextInt(FEMALE_NAMES.length)],
                                       birthDate, "Paris");
        }
    }
    
    private void listPlayers() {
        System.out.println("\n--- PLAYER LIST (" + allPlayers.size() + ") ---");
        for (int i = 0; i < allPlayers.size(); i++) {
            System.out.println((i + 1) + ". " + allPlayers.get(i));
        }
    }
    
    private void listReferees() {
        System.out.println("\n--- REFEREE LIST (" + allReferees.size() + ") ---");
        for (Referee r : allReferees) {
            System.out.println("- " + r);
        }
    }
    
    private void searchPlayer() {
        System.out.print("Name to search: ");
        String search = scanner.nextLine().trim().toLowerCase();
        
        System.out.println("\n--- RESULTS ---");
        boolean found = false;
        for (Player p : allPlayers) {
            if (p.getBirthName().toLowerCase().contains(search) ||
                p.getFirstName().toLowerCase().contains(search)) {
                System.out.println(p);
                System.out.println("  Stats: " + p.getStats());
                found = true;
            }
        }
        if (!found) System.out.println("No player found.");
    }
    
    // ==================== UTILITY METHODS ====================
    private int readInteger() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private LocalDate readDate() throws TennisException {
        String dateStr = scanner.nextLine().trim();
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(dateStr, fmt);
        } catch (DateTimeParseException e) {
            throw new InvalidDataException("date", "expected format DD/MM/YYYY");
        }
    }
    
    // ============================================================
// FILE: TennisApplication.java (CONTINUED - Add these methods to the main class)
// ============================================================

    // ==================== TOURNAMENT MENU ====================
    private void tournamentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TOURNAMENT MANAGEMENT ---");
            System.out.println("1. Create a new tournament");
            if (currentTournament != null) {
                System.out.println("2. View current tournament: " + currentTournament);
                System.out.println("3. Register players");
                System.out.println("4. Initialize draws");
                System.out.println("5. View matches");
                System.out.println("6. Play matches");
                System.out.println("7. Advance to next round");
                System.out.println("8. Tournament summary");
            }
            System.out.println("0. Back");
            System.out.print("Choice: ");
            
            int choice = readInteger();
            
            try {
                switch (choice) {
                    case 1: createTournament(); break;
                    case 2: if (currentTournament != null) tournamentInfo(); break;
                    case 3: if (currentTournament != null) registerPlayers(); break;
                    case 4: if (currentTournament != null) initializeDraws(); break;
                    case 5: if (currentTournament != null) viewMatches(); break;
                    case 6: if (currentTournament != null) playTournamentMatches(); break;
                    case 7: if (currentTournament != null) advanceRound(); break;
                    case 8: if (currentTournament != null) currentTournament.displaySummary(); break;
                    case 0: back = true; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (TennisException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void createTournament() {
        System.out.println("\n--- CREATE A TOURNAMENT ---");
        System.out.println("Available cities:");
        System.out.println("1. Melbourne (Australian Open - Plexicushion)");
        System.out.println("2. Paris (Roland Garros - Clay)");
        System.out.println("3. London (Wimbledon - Grass)");
        System.out.println("4. New York (US Open - Decoturf)");
        System.out.print("Choice: ");
        
        int choice = readInteger();
        String city;
        switch (choice) {
            case 1: city = "Melbourne"; break;
            case 2: city = "Paris"; break;
            case 3: city = "London"; break;
            case 4: city = "New York"; break;
            default: city = "Paris";
        }
        
        System.out.print("Year: ");
        int year = readInteger();
        if (year < 2000 || year > 2100) year = 2024;
        
        currentTournament = new Tournament(city, year);
        
        System.out.print("Generate participants automatically? (Y/N): ");
        if (scanner.nextLine().trim().toUpperCase().equals("Y")) {
            currentTournament.generateParticipantsAutomatically();
        }
        
        System.out.println("Tournament created: " + currentTournament);
    }
    
    private void tournamentInfo() {
        System.out.println("\n--- TOURNAMENT INFO ---");
        System.out.println("Tournament: " + currentTournament.getCity() + " " + currentTournament.getYear());
        System.out.println("Surface: " + currentTournament.getSurface());
        System.out.println("Registered male players: " + currentTournament.getMalePlayers().size());
        System.out.println("Registered female players: " + currentTournament.getFemalePlayers().size());
        System.out.println("Referees: " + currentTournament.getReferees().size());
        System.out.println("Spectators: " + currentTournament.getSpectators().size());
    }
    
    private void registerPlayers() throws TennisException {
        System.out.println("\n--- REGISTER PLAYERS ---");
        System.out.println("1. Register from global list");
        System.out.println("2. Auto-complete to 128 per category");
        System.out.print("Choice: ");
        
        int choice = readInteger();
        
        if (choice == 1) {
            listPlayers();
            System.out.print("Player number to register (0 to cancel): ");
            int num = readInteger();
            if (num > 0 && num <= allPlayers.size()) {
                currentTournament.registerPlayer(allPlayers.get(num - 1));
                System.out.println("Player registered!");
            }
        } else if (choice == 2) {
            // Complete to 128 per category
            while (currentTournament.getMalePlayers().size() < 128) {
                currentTournament.registerPlayer(createRandomPlayer(Gender.MALE));
            }
            while (currentTournament.getFemalePlayers().size() < 128) {
                currentTournament.registerPlayer(createRandomPlayer(Gender.FEMALE));
            }
            System.out.println("Draws completed!");
            tournamentInfo();
        }
    }
    
    private void initializeDraws() {
        if (currentTournament.getMalePlayers().size() < 128 ||
            currentTournament.getFemalePlayers().size() < 128) {
            System.out.println("Need at least 128 players per category!");
            System.out.print("Auto-complete? (Y/N): ");
            if (scanner.nextLine().trim().toUpperCase().equals("Y")) {
                while (currentTournament.getMalePlayers().size() < 128) {
                    currentTournament.registerPlayer(createRandomPlayer(Gender.MALE));
                }
                while (currentTournament.getFemalePlayers().size() < 128) {
                    currentTournament.registerPlayer(createRandomPlayer(Gender.FEMALE));
                }
            } else return;
        }
        
        if (currentTournament.getReferees().isEmpty()) {
            System.out.println("Generating referees...");
            for (int i = 0; i < 10; i++) {
                currentTournament.addReferee(createRandomReferee());
            }
        }
        
        currentTournament.initializeDraws();
    }
    
    private void viewMatches() {
        System.out.println("\n--- TOURNAMENT MATCHES ---");
        System.out.println("1. Men's Singles");
        System.out.println("2. Women's Singles");
        System.out.print("Category: ");
        
        MatchCategory cat = readInteger() == 2 ? 
            MatchCategory.WOMENS_SINGLES : MatchCategory.MENS_SINGLES;
        
        System.out.println("1. Pending matches");
        System.out.println("2. Completed matches");
        System.out.print("Choice: ");
        
        int choice = readInteger();
        
        List<Match> matches = choice == 2 ? 
            currentTournament.getCompletedMatches(cat) : 
            currentTournament.getPendingMatches(cat);
        
        if (matches.isEmpty()) {
            System.out.println("No matches in this category.");
            return;
        }
        
        System.out.println("\n" + (choice == 2 ? "COMPLETED MATCHES" : "PENDING MATCHES") + ":");
        for (int i = 0; i < matches.size(); i++) {
            System.out.println((i + 1) + ". " + matches.get(i));
        }
        
        if (choice == 2) {
            System.out.print("\nView match details? (number or 0): ");
            int num = readInteger();
            if (num > 0 && num <= matches.size()) {
                displayMatchDetails(matches.get(num - 1));
            }
        }
    }
    
    private void displayMatchDetails(Match match) {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("MATCH DETAILS");
        System.out.println("═══════════════════════════════════════");
        System.out.println(match.getPlayer1().getFullName() + " vs " 
                          + match.getPlayer2().getFullName());
        System.out.println("Level: " + match.getLevel().getName());
        System.out.println("Final score: " + match.getMatchScore());
        System.out.println("Winner: " + match.getWinner().getFullName());
        System.out.println("\nStatistics: " + match.getStats());
    }
    
    private void playTournamentMatches() {
        System.out.println("\n--- PLAY MATCHES ---");
        System.out.println("1. Men's Singles");
        System.out.println("2. Women's Singles");
        System.out.print("Category: ");
        
        MatchCategory cat = readInteger() == 2 ? 
            MatchCategory.WOMENS_SINGLES : MatchCategory.MENS_SINGLES;
        
        List<Match> matches = currentTournament.getPendingMatches(cat);
        
        if (matches.isEmpty()) {
            System.out.println("No matches to play. Advance to next round.");
            return;
        }
        
        System.out.println("\nAvailable matches:");
        for (int i = 0; i < matches.size(); i++) {
            System.out.println((i + 1) + ". " + matches.get(i));
        }
        
        System.out.println("\n1. Play a match manually");
        System.out.println("2. Play a match automatically (with details)");
        System.out.println("3. Play a match automatically (no details)");
        System.out.println("4. Play ALL matches automatically");
        System.out.print("Mode: ");
        
        int mode = readInteger();
        
        if (mode >= 1 && mode <= 3) {
            System.out.print("Match number: ");
            int num = readInteger();
            if (num > 0 && num <= matches.size()) {
                Match m = matches.get(num - 1);
                switch (mode) {
                    case 1: m.startManual(scanner); break;
                    case 2: m.startAutomatic(true); break;
                    case 3: m.startAutomatic(false); break;
                }
            }
        } else if (mode == 4) {
            System.out.println("Simulating all matches...");
            for (Match m : matches) {
                m.startAutomatic(false);
                System.out.println("✓ " + m.getWinner().getFullName() + " defeats " 
                                  + m.getLoser().getFullName());
            }
            System.out.println("All round matches completed!");
        }
    }
    
    private void advanceRound() {
        System.out.println("\n1. Men's Singles");
        System.out.println("2. Women's Singles");
        System.out.print("Category: ");
        
        MatchCategory cat = readInteger() == 2 ? 
            MatchCategory.WOMENS_SINGLES : MatchCategory.MENS_SINGLES;
        
        currentTournament.advanceRound(cat);
    }
    
    // ==================== FRIENDLY MATCH ====================
    private void playFriendlyMatch() {
        if (allPlayers.size() < 2) {
            System.out.println("Need at least 2 players. Create some first.");
            return;
        }
        if (allReferees.isEmpty()) {
            System.out.println("Need at least 1 referee. Create one first.");
            return;
        }
        
        System.out.println("\n--- FRIENDLY MATCH ---");
        listPlayers();
        
        System.out.print("Player 1 number: ");
        int n1 = readInteger();
        System.out.print("Player 2 number: ");
        int n2 = readInteger();
        
        if (n1 < 1 || n1 > allPlayers.size() || n2 < 1 || n2 > allPlayers.size() || n1 == n2) {
            System.out.println("Invalid selection.");
            return;
        }
        
        Player p1 = allPlayers.get(n1 - 1);
        Player p2 = allPlayers.get(n2 - 1);
        Referee ref = allReferees.get(random.nextInt(allReferees.size()));
        
        MatchCategory cat = (p1.getGender() == Gender.MALE && p2.getGender() == Gender.MALE) ?
            MatchCategory.MENS_SINGLES : MatchCategory.WOMENS_SINGLES;
        
        Match match = new Match(p1, p2, ref, cat, MatchLevel.FRIENDLY);
        
        System.out.println("\n1. Manual mode");
        System.out.println("2. Automatic mode (with details)");
        System.out.println("3. Automatic mode (no details)");
        System.out.print("Mode: ");
        
        int mode = readInteger();
        
        switch (mode) {
            case 1: match.startManual(scanner); break;
            case 2: match.startAutomatic(true); break;
            default: match.startAutomatic(false); break;
        }
        
        displayMatchDetails(match);
    }
    
    // ==================== STATISTICS ====================
    private void statisticsMenu() {
        System.out.println("\n--- STATISTICS ---");
        System.out.println("1. Player stats");
        System.out.println("2. Player rankings");
        System.out.print("Choice: ");
        
        int choice = readInteger();
        
        if (choice == 1) {
            searchPlayer();
        } else if (choice == 2) {
            // Sort by wins
            List<Player> sorted = new ArrayList<>(allPlayers);
            sorted.sort((a, b) -> b.getStats().getMatchesWon() - a.getStats().getMatchesWon());
            
            System.out.println("\n--- RANKING BY WINS ---");
            for (int i = 0; i < Math.min(20, sorted.size()); i++) {
                Player p = sorted.get(i);
                System.out.println((i + 1) + ". " + p.getFullName() + " - " 
                                  + p.getStats().getMatchesWon() + " wins");
            }
        }
    }
}