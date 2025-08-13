package dao;

import model.Score;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {
    public void saveScore(Score score) {
        String sql = "INSERT INTO scores (user_id, subject_id, score) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, score.getUserId());
            ps.setInt(2, score.getSubjectId());
            ps.setInt(3, score.getScore());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Score> getScoresByUserId(int userId) {
        List<Score> scores = new ArrayList<>();
        String sql = "SELECT * FROM scores WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Score sc = new Score();
                sc.setId(rs.getInt("id"));
                sc.setUserId(rs.getInt("user_id"));
                sc.setSubjectId(rs.getInt("subject_id"));
                sc.setScore(rs.getInt("score"));
                scores.add(sc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return scores;
    }
}
