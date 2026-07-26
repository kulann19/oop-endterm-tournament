package com.tournament;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tournament.db.MatchDAO;
import com.tournament.db.PlayerDAO;
import com.tournament.db.TeamDAO;
import com.tournament.db.TournamentDAO;
import com.tournament.exceptions.DuplicateRegistrationException;
import com.tournament.exceptions.InvalidScoreException;
import com.tournament.exceptions.TeamFullException;

/**
 * Entry point of the Sports Tournament Management System.
 * Console menu implemented with a switch statement.
 *
 * In-memory lists are used to keep the demo simple while DAOs
 * show that the same data can be persisted to the database via JDBC.
 */
public class Main {

    // In-memory storage for the current session
    private static List<Player> players = new ArrayList<>();
    private static List<Team> teams = new ArrayList<>();
    private static List<Tournament> tournaments = new ArrayList<>();

    // DAOs for database persistence
    private static PlayerDAO playerDAO = new PlayerDAO();
    private static TeamDAO teamDAO = new TeamDAO();
    private static TournamentDAO tournamentDAO = new TournamentDAO();
    private static MatchDAO matchDAO = new MatchDAO();

    private static Scanner scanner = new Scanner(System.in);
    private static int nextPlayerId = 1;
    private static int nextTeamId = 1;
    private static int nextTournamentId = 1;
    private static int nextMatchId = 1;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> addTeam();
                case 3 -> createTournament();
                case 4 -> registerPlayerToTournament();
                case 5 -> enterMatchResult();
                case 6 -> viewRankings();
                case 7 -> viewTournamentSchedule();
                case 8 -> deletePlayer();
                case 9 -> running = false;
                default -> System.out.println("Invalid option, try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n===== SPORTS TOURNAMENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Player");
        System.out.println("2. Add Team");
        System.out.println("3. Create Tournament");
        System.out.println("4. Register Player to Tournament");
        System.out.println("5. Enter Match Result");
        System.out.println("6. View Rankings");
        System.out.println("7. View Tournament Schedule");
        System.out.println("8. Delete Player");
        System.out.println("9. Exit");
    }

    private static void addPlayer() {
        System.out.print("Full name: ");
        String name = scanner.nextLine();
        int age = readInt("Age: ");
        System.out.print("Sport (Football/Chess/Tennis): ");
        String sportType = scanner.nextLine();
        System.out.print("Is this a team player? (y/n): ");
        String isTeam = scanner.nextLine();

        // Polymorphism: the variable type is the abstract class Player,
        // but the actual object is IndividualPlayer or TeamPlayer.
        Player player;
        if (isTeam.equalsIgnoreCase("y")) {
            Team team = chooseTeam();
            if (team == null) {
                System.out.println("No team selected, player not added.");
                return;
            }
            player = new TeamPlayer(nextPlayerId++, name, age, sportType, team);
        } else {
            player = new IndividualPlayer(nextPlayerId++, name, age, sportType);
        }
        players.add(player);
        System.out.println("Added: " + player);

        try {
            playerDAO.addPlayer(name, age, sportType,
                    player.isTeamPlayer() ? "TEAM" : "INDIVIDUAL",
                    player.isTeamPlayer() ? ((TeamPlayer) player).getTeam().getId() : null);
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not save player to database: " + e.getMessage());
        }
    }

    private static void addTeam() {
        System.out.print("Team name: ");
        String name = scanner.nextLine();
        System.out.print("Sport type: ");
        String sportType = scanner.nextLine();
        int maxPlayers = readInt("Max players: ");

        Team team = new Team(nextTeamId++, name, sportType, maxPlayers);
        teams.add(team);
        System.out.println("Added: " + team);

        try {
            teamDAO.addTeam(team);
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not save team to database: " + e.getMessage());
        }
    }

    private static void createTournament() {
        System.out.print("Tournament name: ");
        String name = scanner.nextLine();
        System.out.print("Sport (Football/Chess/Tennis): ");
        String sportName = scanner.nextLine();
        double baseFee = readDouble("Base entry fee: ");

        // Polymorphism: Sport reference holds a concrete sport object
        Sport sport = createSport(sportName);
        if (sport == null) {
            System.out.println("Unknown sport. Tournament not created.");
            return;
        }

        Tournament tournament = new Tournament(nextTournamentId++, name, sport, LocalDate.now(), baseFee);
        tournaments.add(tournament);
        System.out.println("Created: " + tournament + ", entry fee = " + tournament.calculateEntryFee());

        try {
            tournamentDAO.addTournament(name, sport.getName(), LocalDate.now(), baseFee);
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not save tournament to database: " + e.getMessage());
        }
    }

    private static void registerPlayerToTournament() {
        Tournament tournament = chooseTournament();
        Player player = choosePlayer();
        if (tournament == null || player == null) return;

        try {
            tournament.registerPlayer(player);
            System.out.println(player.getFullName() + " registered for " + tournament.getName());
            tournamentDAO.registerPlayer(tournament.getId(), player.getId(), LocalDate.now());
        } catch (DuplicateRegistrationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not save registration to database: " + e.getMessage());
        }
    }

    private static void enterMatchResult() {
        Tournament tournament = chooseTournament();
        if (tournament == null) return;
        Player playerA = choosePlayer();
        Player playerB = choosePlayer();
        if (playerA == null || playerB == null) return;

        double scoreA = readDouble("Score for " + playerA.getFullName() + ": ");
        double scoreB = readDouble("Score for " + playerB.getFullName() + ": ");

        try {
            Match match = new Match(nextMatchId++, playerA, playerB, tournament.getSport(), LocalDate.now());
            match.setResult(scoreA, scoreB); // validated polymorphically inside Sport
            tournament.addMatch(match);
            System.out.println("Match recorded: " + match);

            matchDAO.addMatch(tournament.getId(), playerA.getId(), playerB.getId(), scoreA, scoreB, LocalDate.now());
        } catch (InvalidScoreException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not save match to database: " + e.getMessage());
        }
    }

    private static void viewRankings() {
        System.out.println("\n--- Player Rankings ---");
        players.stream()
                .sorted((p1, p2) -> p2.getRanking() - p1.getRanking())
                .forEach(p -> System.out.println(p.getFullName() + " - " + p.getRanking() + " pts"));
    }

    private static void viewTournamentSchedule() {
        Tournament tournament = chooseTournament();
        if (tournament == null) return;
        System.out.println("\n--- Matches for " + tournament.getName() + " ---");
        for (Match m : tournament.getMatches()) {
            System.out.println(m);
        }
    }

    private static void deletePlayer() {
        Player player = choosePlayer();
        if (player == null) return;
        players.remove(player);
        System.out.println("Removed: " + player.getFullName());

        try {
            playerDAO.deletePlayer(player.getId());
        } catch (SQLException e) {
            System.out.println("(DB warning) Could not delete player from database: " + e.getMessage());
        }
    }

    // ---------- Helper methods ----------

    private static Sport createSport(String sportName) {
        return switch (sportName.trim().toLowerCase()) {
            case "football" -> new FootballSport();
            case "chess" -> new ChessSport();
            case "tennis" -> new TennisSport();
            default -> null;
        };
    }

    private static Team chooseTeam() {
        if (teams.isEmpty()) {
            System.out.println("No teams available. Create a team first.");
            return null;
        }
        for (Team t : teams) {
            System.out.println(t.getId() + " - " + t);
        }
        int id = readInt("Choose team id: ");
        for (Team t : teams) {
            if (t.getId() == id) {
                try {
                    return t;
                } finally {
                    // demonstrates catching TeamFullException when adding later
                }
            }
        }
        return null;
    }

    private static Tournament chooseTournament() {
        if (tournaments.isEmpty()) {
            System.out.println("No tournaments available.");
            return null;
        }
        for (Tournament t : tournaments) {
            System.out.println(t.getId() + " - " + t);
        }
        int id = readInt("Choose tournament id: ");
        return tournaments.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }

    private static Player choosePlayer() {
        if (players.isEmpty()) {
            System.out.println("No players available.");
            return null;
        }
        for (Player p : players) {
            System.out.println(p.getId() + " - " + p);
        }
        int id = readInt("Choose player id: ");
        return players.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number (e.g. 5).");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (e.g. 10.5 or 10,5).");
            }
        }
    }
}