package ru.itis.servlets.achievement;

import ru.itis.DB.interfaceRepository.AchievementRepository;
import ru.itis.Keys;
import ru.itis.models.Achievement;
import ru.itis.models.Game;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/games_achievement")
public class GamesAchievementServlet extends HttpServlet {

    private AchievementRepository achievementRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        achievementRepository = (AchievementRepository) config.getServletContext().getAttribute("achievementRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);

        if (game == null) {
            resp.sendRedirect("/game_catalog");
            return;
        }

        try {
            List<Achievement> achievementList = achievementRepository.getAllGamesAchievement(game.getId());
            req.setAttribute("achievements", achievementList);
            req.setAttribute("game", game);
            req.getRequestDispatcher("/jsp/gamesAchievement.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }
}
