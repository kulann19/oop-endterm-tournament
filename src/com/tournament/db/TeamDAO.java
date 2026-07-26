package com.tournament.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.tournament.Team;

/**
 * Data Access Object for the "teams" table.
 * Handles Create, Read, Update, Delete operations via JDBC.
 */
public class TeamDAO {

    public void addTeam(Team team) throws SQLException {
        String sql = "INSERT INTO teams (team_name, sport_type, max_players) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, team.getName());
            ps.setString(2, team.getSportType());
            ps.setInt(3, team.getPlayers().size());
            ps.executeUpdate();
        }
    }

    public List<Team> getAllTeams() throws SQLException {
        List<Team> teams = new ArrayList<>();
        String sql = "SELECT * FROM teams";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Team t = new Team(
                        rs.getInt("team_id"),
                        rs.getString("team_name"),
                        rs.getString("sport_type"),
                        rs.getInt("max_players"));
                teams.add(t);
            }
        }
        return teams;
    }

    public void updateTeamName(int teamId, String newName) throws SQLException {
        String sql = "UPDATE teams SET team_name = ? WHERE team_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newName);
            ps.setInt(2, teamId);
            ps.executeUpdate();
        }
    }

    public void deleteTeam(int teamId) throws SQLException {
        String sql = "DELETE FROM teams WHERE team_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ps.executeUpdate();
        }
    }
}
