package com.tournament;

/**
 * Abstract class representing any player in the system.
 * Inherits from Person (inheritance) and implements Rankable (interface).
 */
public abstract class Player extends Person implements Rankable {

    private String sportType;
    private int ranking;

    public Player(int id, String fullName, int age, String sportType) {
        super(id, fullName, age); // call to parent constructor
        this.sportType = sportType;
        this.ranking = 0;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    @Override
    public int getRanking() {
        return ranking;
    }

    @Override
    public void updateRanking(int points) {
        this.ranking += points;
    }

    // Every player type must say whether it plays alone or in a team
    public abstract boolean isTeamPlayer();

    @Override
    public String getRole() {
        return "Player";
    }
}
