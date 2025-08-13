package servlet;

import dao.QuestionDAO;
import model.Question;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {
    private Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/onlinequiz";
        String username = "root";
        String password = "janu";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String subjectIdStr = request.getParameter("subjectId");
        int subjectId = 0;
        if (subjectIdStr != null) {
            subjectId = Integer.parseInt(subjectIdStr);
        }

        try (Connection conn = getConnection()) {
            QuestionDAO questionDAO = new QuestionDAO(conn);
            List<Question> questions = questionDAO.getQuestionsBySubjectId(subjectId);

            request.setAttribute("questions", questions);
            request.setAttribute("subject", "Subject " + subjectId); // or fetch subject name from DB
            request.setAttribute("subjectId", subjectId);

            request.getRequestDispatcher("/quiz.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Error fetching questions", e);
        }
    }
}
