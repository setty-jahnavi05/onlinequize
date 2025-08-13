package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import dao.LeaderboardDAO;
import model.LeaderboardEntry;

import java.util.List;

@WebServlet("/leaderboard")
public class LeaderboardServlet extends HttpServlet {
    private LeaderboardDAO leaderboardDAO = new LeaderboardDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<LeaderboardEntry> leaderboard = leaderboardDAO.getTopScores();
        request.setAttribute("leaderboard", leaderboard);
        request.getRequestDispatcher("leaderboard.jsp").forward(request, response);
    }
}
