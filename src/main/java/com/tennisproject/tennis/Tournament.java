package com.tennisproject.tennis;

import java.time.LocalDate;
import java.util.*;

public class Tournament {
    private String city;
    private int year;
    private Surface surface;
    private List<Player> malePlayers;
    private List<Player> femalePlayers;
    private List<Referee> referees;
    private List<StandardSpectator> spectators;
    private Map<MatchCategory, List<Match>> matchesByCategory;
    private Map<MatchCategory, List<List<Match>>> roundsByCategory;
    private boolean inProgress;
    private Random random;
    
    // Data for automatic generation
    private static final String[] MALE_FIRST_NAMES = {"Roger", "Rafael", "Novak", "Andy", "Stan", 
        "Dominic", "Alexander", "Stefanos", "Daniil", "Andrey", "Matteo", "Jannik",
        "Carlos", "Holger", "Taylor", "Frances", "Felix", "Hubert", "Casper", "Cameron"};
    private static final String[] FEMALE_FIRST_NAMES = {"Serena", "Venus", "Maria", "Simona", "Naomi",
        "Ashleigh", "Iga", "Aryna", "Jessica", "Coco", "Emma", "Leylah", "Bianca", "Anett",
        "Ons", "Caroline", "Petra", "Karolina", "Belinda", "Garbine"};
    private static final String[] LAST_NAMES = {"Smith", "Johnson", "Williams", "Brown", "Jones",
        "Garcia", "Miller", "Davis", "Rodriguez", "Martinez", "Wilson", "Anderson", "Taylor",
        "Thomas", "Moore", "Jackson", "Martin", "Lee", "Thompson", "White", "Harris",
        "Clark", "Lewis", "Robinson", "Walker", "Young", "Allen", "King", "Wright"};
    private static final String[] NATIONALITIES = {"France", "Spain", "Italy", "USA", 
        "Germany", "Switzerland", "Serbia", "Russia", "Australia", "UK", "Japan", "Canada"};
    private static final String[] CITIES = {"Paris", "Lyon", "Madrid", "Rome", "Berlin",
        "London", "New York", "Tokyo", "Sydney", "Toronto", "Zurich", "Belgrade"};
    private static final String[] STANDS = {"A", "B", "C", "D", "AA", "BB", "Centre Court", 
        "Court 1", "Main Arena"};
    
    public Tournament(String city, int year) {
        this.city = city;
        this.year = year;
        this.surface = Surface.fromCity(city);
        this.malePlayers = new ArrayList<>();
        this.femalePlayers = new ArrayList<>();
        this.referees = new ArrayList<>();
        this.spectators = new ArrayList<>();
        this.matchesByCategory = new HashMap<>();
        this.roundsByCategory = new HashMap<>();
        this.random = new Random();
        
        matchesByCategory.put(MatchCategory.MENS_SINGLES, new ArrayList<>());
        matchesByCategory.put(MatchCategory.WOMENS_SINGLES, new ArrayList<>());
        roundsByCategory.put(MatchCategory.MENS_SINGLES, new ArrayList<>());
        roundsByCategory.put(MatchCategory.WOMENS_SINGLES, new ArrayList<>());
    }
    
    /**
     * Generate all participants automatically
     */
    public void generateParticipantsAutomatically() {
        System.out.println("Automatically generating participants...");
        
        // Generate 140 male players
        for (int i = 0; i < 140; i++) {
            malePlayers.add(generateMalePlayer());
        }
        
        // Generate 140 female players  
        for (int i = 0; i < 140; i++) {
            femalePlayers.add(generateFemalePlayer());
        }
        
        // Generate 10 referees
        for (int i = 0; i < 10; i++) {
            referees.add(generateReferee());
        }
        
        // Generate 150 spectators
        for (int i = 0; i < 150; i++) {
            spectators.add(generateSpectator());
        }
        
        System.out.println("Generated: " + malePlayers.size() + " male players, " 
                          + femalePlayers.size() + " female players, "
                          + referees.size() + " referees, "
                          + spectators.size() + " spectators");
    }
    
    private MalePlayer generateMalePlayer() {
        String firstName = MALE_FIRST_NAMES[random.nextInt(MALE_FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate birthDate = LocalDate.of(1985 + random.nextInt(20), 
                                           1 + random.nextInt(12), 
                                           1 + random.nextInt(28));
        String birthPlace = CITIES[random.nextInt(CITIES.length)];
        PlayingHand hand = random.nextInt(10) < 8 ? PlayingHand.RIGHT_HANDED : PlayingHand.LEFT_HANDED;
        
        MalePlayer p = new MalePlayer(lastName, firstName, birthDate, birthPlace, hand);
        p.setNationality(NATIONALITIES[random.nextInt(NATIONALITIES.length)]);
        p.setHeight(170 + random.nextInt(30));
        p.setWeight(65 + random.nextInt(25));
        return p;
    }
    
    private FemalePlayer generateFemalePlayer() {
        String firstName = FEMALE_FIRST_NAMES[random.nextInt(FEMALE_FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate birthDate = LocalDate.of(1990 + random.nextInt(15),
                                           1 + random.nextInt(12),
                                           1 + random.nextInt(28));
        String birthPlace = CITIES[random.nextInt(CITIES.length)];
        PlayingHand hand = random.nextInt(10) < 8 ? PlayingHand.RIGHT_HANDED : PlayingHand.LEFT_HANDED;
        
        FemalePlayer p = new FemalePlayer(lastName, firstName, birthDate, birthPlace, hand);
        p.setNationality(NATIONALITIES[random.nextInt(NATIONALITIES.length)]);
        p.setHeight(160 + random.nextInt(25));
        p.setWeight(55 + random.nextInt(20));
        return p;
    }
    
    private Referee generateReferee() {
        String firstName = random.nextBoolean() ? 
            MALE_FIRST_NAMES[random.nextInt(MALE_FIRST_NAMES.length)] : 
            FEMALE_FIRST_NAMES[random.nextInt(FEMALE_FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        Gender gender = random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
        LocalDate birthDate = LocalDate.of(1960 + random.nextInt(30),
                                           1 + random.nextInt(12),
                                           1 + random.nextInt(28));
        String birthPlace = CITIES[random.nextInt(CITIES.length)];
        
        Referee r = new Referee(lastName, firstName, gender, birthDate, birthPlace);
        r.setNationality(NATIONALITIES[random.nextInt(NATIONALITIES.length)]);
        return r;
    }
    
    private StandardSpectator generateSpectator() {
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        LocalDate birthDate = LocalDate.of(1950 + random.nextInt(60),
                                           1 + random.nextInt(12),
                                           1 + random.nextInt(28));
        String birthPlace = CITIES[random.nextInt(CITIES.length)];
        
        StandardSpectator s;
        if (random.nextBoolean()) {
            String firstName = MALE_FIRST_NAMES[random.nextInt(MALE_FIRST_NAMES.length)];
            s = new MaleSpectator(lastName, firstName, birthDate, birthPlace);
        } else {
            String firstName = FEMALE_FIRST_NAMES[random.nextInt(FEMALE_FIRST_NAMES.length)];
            s = new FemaleSpectator(lastName, firstName, birthDate, birthPlace);
        }
        
        s.setSeat(STANDS[random.nextInt(STANDS.length)],
                  1 + random.nextInt(500),
                  50 + random.nextInt(450));
        return s;
    }
    
    /**
     * Initialize tournament brackets with 128 players per category
     */
    public void initializeDraws() {
        System.out.println("Initializing draws...");
        
        // Shuffle and take first 128
        Collections.shuffle(malePlayers);
        Collections.shuffle(femalePlayers);
        
        List<Player> mensDraw = new ArrayList<>(malePlayers.subList(0, 
            Math.min(128, malePlayers.size())));
        List<Player> womensDraw = new ArrayList<>(femalePlayers.subList(0,
            Math.min(128, femalePlayers.size())));
        
        // Create first round matches
        createRoundMatches(mensDraw, MatchCategory.MENS_SINGLES, MatchLevel.FIRST_ROUND);
        createRoundMatches(womensDraw, MatchCategory.WOMENS_SINGLES, MatchLevel.FIRST_ROUND);
        
        inProgress = true;
        System.out.println("Draws initialized with 64 matches per category (1st round)");
    }
    
    private void createRoundMatches(List<Player> players, MatchCategory cat, MatchLevel level) {
        List<Match> roundMatches = new ArrayList<>();
        
        for (int i = 0; i < players.size(); i += 2) {
            if (i + 1 < players.size()) {
                Referee ref = referees.get(random.nextInt(referees.size()));
                Match m = new Match(players.get(i), players.get(i + 1), ref, cat, level);
                
                // Add some spectators to each match
                int numSpectators = 50 + random.nextInt(100);
                for (int j = 0; j < numSpectators && j < spectators.size(); j++) {
                    m.addSpectator(spectators.get(j));
                }
                
                roundMatches.add(m);
                matchesByCategory.get(cat).add(m);
            }
        }
        
        roundsByCategory.get(cat).add(roundMatches);
    }
    
    /**
     * Progress to next round after current round is complete
     */
    public boolean advanceRound(MatchCategory category) {
        List<List<Match>> rounds = roundsByCategory.get(category);
        if (rounds.isEmpty()) return false;
        
        List<Match> lastRound = rounds.get(rounds.size() - 1);
        
        // Check all matches are complete
        for (Match m : lastRound) {
            if (!m.isFinished()) {
                System.out.println("Not all matches in the current round are finished!");
                return false;
            }
        }
        
        // Get winners
        List<Player> winners = new ArrayList<>();
        for (Match m : lastRound) {
            winners.add(m.getWinner());
        }
        
        if (winners.size() <= 1) {
            System.out.println("Tournament finished! Winner: " + winners.get(0).getFullName());
            return false;
        }
        
        // Determine next round level
        MatchLevel nextLevel = getNextLevel(rounds.size());
        
        createRoundMatches(winners, category, nextLevel);
        System.out.println("Next round created: " + nextLevel.getName() 
                          + " with " + (winners.size() / 2) + " matches");
        
        return true;
    }
    
    private MatchLevel getNextLevel(int currentRound) {
        switch (currentRound) {
            case 1: return MatchLevel.SECOND_ROUND;
            case 2: return MatchLevel.THIRD_ROUND;
            case 3: return MatchLevel.ROUND_OF_16;
            case 4: return MatchLevel.QUARTER_FINAL;
            case 5: return MatchLevel.SEMI_FINAL;
            case 6: return MatchLevel.FINAL;
            default: return MatchLevel.FRIENDLY;
        }
    }
    
    /**
     * Get matches for a specific round
     */
    public List<Match> getRoundMatches(MatchCategory cat, int round) {
        List<List<Match>> rounds = roundsByCategory.get(cat);
        if (round >= 0 && round < rounds.size()) {
            return rounds.get(round);
        }
        return new ArrayList<>();
    }
    
    /**
     * Get pending matches (not yet played)
     */
    public List<Match> getPendingMatches(MatchCategory cat) {
        List<Match> pending = new ArrayList<>();
        for (Match m : matchesByCategory.get(cat)) {
            if (!m.isFinished()) {
                pending.add(m);
            }
        }
        return pending;
    }
    
    /**
     * Get completed matches
     */
    public List<Match> getCompletedMatches(MatchCategory cat) {
        List<Match> completed = new ArrayList<>();
        for (Match m : matchesByCategory.get(cat)) {
            if (m.isFinished()) {
                completed.add(m);
            }
        }
        return completed;
    }
    
    /**
     * Tournament summary statistics
     */
    public void displaySummary() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         TOURNAMENT SUMMARY                 ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║ " + city + " " + year + " | Surface: " + surface);
        System.out.println("╠════════════════════════════════════════════╣");
        
        for (MatchCategory cat : new MatchCategory[]{MatchCategory.MENS_SINGLES, 
                                                      MatchCategory.WOMENS_SINGLES}) {
            List<Match> matches = matchesByCategory.get(cat);
            int completed = 0, totalSets = 0, totalGames = 0, totalRallies = 0;
            
            for (Match m : matches) {
                if (m.isFinished()) {
                    completed++;
                    totalSets += m.getStats().getNumberOfSets();
                    totalGames += m.getStats().getNumberOfGames();
                    totalRallies += m.getStats().getNumberOfRallies();
                }
            }
            
            System.out.println("║ " + cat + ":");
            System.out.println("║   Matches: " + completed + "/" + matches.size());
            System.out.println("║   Sets played: " + totalSets);
            System.out.println("║   Games played: " + totalGames);
            System.out.println("║   Rallies: " + totalRallies);
        }
        
        System.out.println("║ Registered spectators: " + spectators.size());
        System.out.println("╚════════════════════════════════════════════╝");
    }
    
    // Add/Register methods
    public void registerPlayer(Player p) {
        if (p.getGender() == Gender.MALE) {
            malePlayers.add(p);
        } else {
            femalePlayers.add(p);
        }
    }
    
    public void addReferee(Referee r) { referees.add(r); }
    public void addSpectator(StandardSpectator s) { spectators.add(s); }
    
    // Getters
    public String getCity() { return city; }
    public int getYear() { return year; }
    public Surface getSurface() { return surface; }
    public List<Player> getMalePlayers() { return malePlayers; }
    public List<Player> getFemalePlayers() { return femalePlayers; }
    public List<Referee> getReferees() { return referees; }
    public List<StandardSpectator> getSpectators() { return spectators; }
    public boolean isInProgress() { return inProgress; }
    
    @Override
    public String toString() {
        return "Tournament " + city + " " + year + " (" + surface + ")";
    }
}