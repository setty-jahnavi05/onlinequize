package servlet;

import dao.QuestionDAO;
import model.Question;
import model.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    private Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/onlinequiz";
        String username = "root";
        String password = "janu";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String subjectIdStr = request.getParameter("subjectId");
        int subjectId = 0;
        if (subjectIdStr != null) {
            subjectId = Integer.parseInt(subjectIdStr);
        }

        try (Connection conn = getConnection()) {
            QuestionDAO questionDAO = new QuestionDAO(conn);
            List<Question> questions = questionDAO.getQuestionsBySubjectId(subjectId);

            int score = 0;
            List<Result> results = new ArrayList<>();

            for (Question q : questions) {
                String userAnswer = request.getParameter("question_" + q.getId());
                if (userAnswer == null || userAnswer.isEmpty()) {
                    userAnswer = "Not Answered";
                }

                boolean correct = userAnswer.equalsIgnoreCase(q.getAnswer());
                if (correct) score++;

                Result res = new Result();
                res.setQuestion(q);
                res.setUserAnswer(userAnswer);
                res.setCorrect(correct);
                results.add(res);
            }

            request.setAttribute("score", score);
            request.setAttribute("total", questions.size());
            request.setAttribute("results", results);

            request.getRequestDispatcher("/result.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Error calculating results", e);
        }
    }
}
