package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import dao.QuestionDAO;
import dao.ScoreDAO;
import model.Question;
import model.QuestionResult;
import model.Score;
import model.User;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    private QuestionDAO questionDAO = new QuestionDAO();
    private ScoreDAO scoreDAO = new ScoreDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");

        int subjectId = Integer.parseInt(request.getParameter("subjectId"));
        List<Question> questions = questionDAO.getQuestionsBySubjectId(subjectId);

        int score = 0;
        List<QuestionResult> results = new ArrayList<>();
        for (Question q : questions) {
            String userAnswer = request.getParameter("question_" + q.getId());
            boolean correct = userAnswer != null && userAnswer.equalsIgnoreCase(q.getAnswer());
            if (correct) {
                score++;
            }
            if (userAnswer == null) {
                userAnswer = "Not Answered";
            }
            results.add(new QuestionResult(q, userAnswer, correct));
        }

        Score scoreObj = new Score();
        scoreObj.setUserId(user.getId());
        scoreObj.setSubjectId(subjectId);
        scoreObj.setScore(score);
        scoreDAO.saveScore(scoreObj);

        request.setAttribute("score", score);
        request.setAttribute("total", questions.size());
        request.setAttribute("results", results);  // pass results to JSP

        request.getRequestDispatcher("result.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("dashboard");
    }
}
