package com.tournament.db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the "matches" table.
 */
public class MatchDAO {

    public void addMatch(int tournamentId, int playerAId, int playerBId,
                          double scoreA, double scoreB, LocalDate date) throws SQLException {
        String sql = "INSERT INTO matches (tournament_id, player_a_id, player_b_id, score_a, score_b, match_date) " +
                      "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ps.setInt(2, playerAId);
            ps.setInt(3, playerBId);
            ps.setDouble(4, scoreA);
            ps.setDouble(5, scoreB);
            ps.setDate(6, Date.valueOf(date));
            ps.executeUpdate();
        }
    }

    public List<String> getMatchesByTournament(int tournamentId) throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT * FROM matches WHERE tournament_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add("Match #" + rs.getInt("match_id") + ": player " +
                            rs.getInt("player_a_id") + " " + rs.getDouble("score_a") + " - " +
                            rs.getDouble("score_b") + " player " + rs.getInt("player_b_id") +
                            " (" + rs.getDate("match_date") + ")");
                }
            }
        }
        return result;
    }

    public void deleteMatch(int matchId) throws SQLException {
        String sql = "DELETE FROM matches WHERE match_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matchId);
            ps.executeUpdate();
        }
    }
}
