package com.tournament;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.tournament.exceptions.DuplicateRegistrationException;

/**
 * Represents a tournament: a set of registered players competing
 * in a series of matches for a particular Sport.
 * Implements Payable because every tournament has an entry fee.
 */
public class Tournament implements Payable {

    private int id;
    private String name;
    private Sport sport;
    private LocalDate startDate;
    private double baseEntryFee;
    private List<Player> registeredPlayers;
    private List<Match> matches;

    public Tournament(int id, String name, Sport sport, LocalDate startDate, double baseEntryFee) {
        this.id = id;
        this.name = name;
        this.sport = sport;
        this.startDate = startDate;
        this.baseEntryFee = baseEntryFee;
        this.registeredPlayers = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Sport getSport() {
        return sport;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public List<Player> getRegisteredPlayers() {
        return registeredPlayers;
    }

    public List<Match> getMatches() {
        return matches;
    }

    /**
     * Registers a player for this tournament.
     * Throws a custom checked exception if already registered.
     */
    public void registerPlayer(Player player) throws DuplicateRegistrationException {
        if (registeredPlayers.contains(player)) {
            throw new DuplicateRegistrationException(
                    player.getFullName() + " is already registered for \"" + name + "\".");
        }
        registeredPlayers.add(player);
    }

    public void addMatch(Match match) {
        matches.add(match);
    }

    /**
     * Entry fee grows slightly with the number of already registered
     * players (simple demo rule to justify overriding-ready logic).
     */
    @Override
    public double calculateEntryFee() {
        return baseEntryFee + (registeredPlayers.size() * 0.5);
    }

    @Override
    public String toString() {
        return "Tournament #" + id + " \"" + name + "\" [" + sport + "], starts " + startDate +
                ", players: " + registeredPlayers.size();
    }
}
