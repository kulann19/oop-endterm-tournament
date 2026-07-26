package com.tournament;

/**
 * Player that belongs to a team (e.g. football, volleyball).
 */
public class TeamPlayer extends Player {

    private Team team; // association with a Team object

    public TeamPlayer(int id, String fullName, int age, String sportType, Team team) {
        super(id, fullName, age, sportType);
        this.team = team;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public boolean isTeamPlayer() {
        return true;
    }

    @Override
    public String getRole() {
        return "Team Player (" + (team != null ? team.getName() : "no team") + ")";
    }
}
