package com.tournament;

/**
 * Player that competes alone (e.g. chess, tennis).
 */
public class IndividualPlayer extends Player {

    public IndividualPlayer(int id, String fullName, int age, String sportType) {
        super(id, fullName, age, sportType);
    }

    @Override
    public boolean isTeamPlayer() {
        return false;
    }

    // Overriding getRole() from Person (through Player)
    @Override
    public String getRole() {
        return "Individual Player";
    }
}
