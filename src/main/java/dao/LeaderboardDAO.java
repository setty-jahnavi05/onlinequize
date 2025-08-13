package dao;

import model.LeaderboardEntry;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardDAO {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/your_db_name";
    private static final String DB_USER = "your_db_user";
    private static final String DB_PASS = "your_db_password";

    public List<LeaderboardEntry> getTopScores() {
        List<LeaderboardEntry> leaderboard = new ArrayList<>();

        String sql = "SELECT username, subject, score FROM scores ORDER BY score DESC LIMIT 10";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LeaderboardEntry entry = new LeaderboardEntry();
                entry.setUsername(rs.getString("username"));
                entry.setSubject(rs.getString("subject"));
                entry.setScore(rs.getInt("score"));
                leaderboard.add(entry);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            // handle exception
        }

        return leaderboard;
    }
}
