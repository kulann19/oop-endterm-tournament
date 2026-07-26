package com.tournament;

import java.util.ArrayList;
import java.util.List;
import com.tournament.exceptions.TeamFullException;

/**
 * Represents a team of TeamPlayer objects.
 * Implements Rankable, so a whole team can also be ranked.
 */
public class Team implements Rankable {

    private int id;
    private String name;
    private String sportType;
    private int maxPlayers;
    private List<TeamPlayer> players;
    private int ranking;

    public Team(int id, String name, String sportType, int maxPlayers) {
        this.id = id;
        this.name = name;
        this.sportType = sportType;
        this.maxPlayers = maxPlayers;
        this.players = new ArrayList<>();
        this.ranking = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSportType() {
        return sportType;
    }

    public List<TeamPlayer> getPlayers() {
        return players;
    }

    /**
     * Adds a player to the team.
     * Throws a custom checked exception if the team is already full.
     */
    public void addPlayer(TeamPlayer player) throws TeamFullException {
        if (players.size() >= maxPlayers) {
            throw new TeamFullException("Team \"" + name + "\" already has " + maxPlayers + " players.");
        }
        players.add(player);
    }

    @Override
    public int getRanking() {
        return ranking;
    }

    @Override
    public void updateRanking(int points) {
        this.ranking += points;
    }

    @Override
    public String toString() {
        return "Team #" + id + " \"" + name + "\" (" + sportType + "), players: " + players.size() + "/" + maxPlayers;
    }
}
