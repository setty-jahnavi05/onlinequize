package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Question;

public class QuestionDAO {
    private Connection conn;

    public QuestionDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Question> getQuestionsBySubjectId(int subjectId) throws SQLException {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE subject_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuestionText(rs.getString("question_text"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setAnswer(rs.getString("correct_answer"));  // use correct_answer column
                questions.add(q);
            }
        }
        return questions;
    }
}
