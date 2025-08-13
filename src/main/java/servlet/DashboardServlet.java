package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import dao.SubjectDAO;
import dao.UserDAO;
import dao.ScoreDAO;
import dao.QuestionDAO;
import model.Subject;
import model.User;
import model.Score;
import model.Question;

import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private SubjectDAO subjectDAO = new SubjectDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        List<Subject> subjects = subjectDAO.getAllSubjects();
        request.setAttribute("subjects", subjects);
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}
