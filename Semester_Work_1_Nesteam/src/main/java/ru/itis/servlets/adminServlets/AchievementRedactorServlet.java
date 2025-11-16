package ru.itis.servlets.adminServlets;

import ru.itis.DB.implementationRepository.AchievementRepositoryJdbcImpl;
import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.models.Achievement;
import ru.itis.models.Game;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/achievement_redactor")
public class AchievementRedactorServlet extends HttpServlet {

    private AchievementRepositoryJdbcImpl achievementRepository;
    private GameRepository gameRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        achievementRepository = (AchievementRepositoryJdbcImpl) config.getServletContext().getAttribute("achievementRepository");
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Game> allGames = gameRepository.findAll();
            List<Achievement> allAchievements = achievementRepository.findAll();

            req.setAttribute("games", allGames);
            req.setAttribute("achievements", allAchievements);

            req.getRequestDispatcher("/jsp/admin_jsp/achievementRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Error accessing database", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("create".equals(action)) {
            handleCreateAchievement(req, resp);
        } else if ("delete".equals(action)) {
            handleDeleteAchievement(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action");
        }
    }

    private void handleCreateAchievement(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String name = req.getParameter("name");
            int experience = Integer.parseInt(req.getParameter("experience"));

            Achievement achievement = Achievement.builder()
                    .game_id(gameId)
                    .name(name)
                    .NumOfExperience(experience)
                    .build();

            boolean isSaved = achievementRepository.save(achievement);

            if (isSaved) {
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?success=created");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=create_failed");
            }

        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=invalid_input");
        }
    }

    private void handleDeleteAchievement(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long achievementId = Long.parseLong(req.getParameter("achievementId"));
            boolean isDeleted = achievementRepository.delete(achievementId);

            if (isDeleted) {
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?success=deleted");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=invalid_id");
        }
    }
}