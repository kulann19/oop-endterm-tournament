package com.tournament.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the "players" table.
 * Note: for simplicity this DAO works with raw fields instead of
 * reconstructing full Player objects, since Player is abstract and
 * the concrete subtype (Individual/Team) is chosen by player_type.
 */
public class PlayerDAO {

    public void addPlayer(String fullName, int age, String sportType,
                           String playerType, Integer teamId) throws SQLException {
        String sql = "INSERT INTO players (full_name, age, sport_type, player_type, team_id) " +
                      "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setInt(2, age);
            ps.setString(3, sportType);
            ps.setString(4, playerType);
            if (teamId != null) {
                ps.setInt(5, teamId);
            } else {
                ps.setNull(5, Types.INTEGER);
            }
            ps.executeUpdate();
        }
    }

    public List<String> getAllPlayersAsText() throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT * FROM players";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                result.add("#" + rs.getInt("player_id") + " " + rs.getString("full_name") +
                        " (" + rs.getInt("age") + ") - " + rs.getString("sport_type") +
                        " [" + rs.getString("player_type") + "], rating=" + rs.getInt("rating"));
            }
        }
        return result;
    }

    public void updateRating(int playerId, int newRating) throws SQLException {
        String sql = "UPDATE players SET rating = ? WHERE player_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newRating);
            ps.setInt(2, playerId);
            ps.executeUpdate();
        }
    }

    public void deletePlayer(int playerId) throws SQLException {
        String sql = "DELETE FROM players WHERE player_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playerId);
            ps.executeUpdate();
        }
    }
}
