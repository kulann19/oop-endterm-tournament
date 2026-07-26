package com.tournament.db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the "tournaments" table.
 */
public class TournamentDAO {

    public void addTournament(String name, String sportType, LocalDate startDate, double entryFee) throws SQLException {
        String sql = "INSERT INTO tournaments (name, sport_type, start_date, entry_fee) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, sportType);
            ps.setDate(3, Date.valueOf(startDate));
            ps.setDouble(4, entryFee);
            ps.executeUpdate();
        }
    }

    public List<String> getAllTournamentsAsText() throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT * FROM tournaments";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                result.add("#" + rs.getInt("tournament_id") + " " + rs.getString("name") +
                        " [" + rs.getString("sport_type") + "], starts " + rs.getDate("start_date") +
                        ", fee=" + rs.getDouble("entry_fee"));
            }
        }
        return result;
    }

    public void registerPlayer(int tournamentId, int playerId, LocalDate date) throws SQLException {
        String sql = "INSERT INTO registrations (tournament_id, player_id, registration_date) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ps.setInt(2, playerId);
            ps.setDate(3, Date.valueOf(date));
            ps.executeUpdate();
        }
    }

    public void deleteTournament(int tournamentId) throws SQLException {
        String sql = "DELETE FROM tournaments WHERE tournament_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ps.executeUpdate();
        }
    }
}
