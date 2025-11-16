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
            // Получаем списки всех игр и всех достижений для отображения на странице
            List<Game> allGames = gameRepository.findAll();
            List<Achievement> allAchievements = achievementRepository.findAll();

            // Устанавливаем атрибуты для передачи в JSP
            req.setAttribute("games", allGames);
            req.setAttribute("achievements", allAchievements);

            // Перенаправляем на JSP страницу редактора достижений
            req.getRequestDispatcher("/jsp/admin_jsp/achievementRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            // Обработка ошибок базы данных
            throw new ServletException("Error accessing database", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // Определяем действие: create или delete

        if ("create".equals(action)) {
            // Обработка создания нового достижения
            handleCreateAchievement(req, resp);
        } else if ("delete".equals(action)) {
            // Обработка удаления достижения
            handleDeleteAchievement(req, resp);
        } else {
            // Если действие не распознано, возвращаем ошибку
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action");
        }
    }

    private void handleCreateAchievement(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем параметры из формы создания достижения
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String name = req.getParameter("name");
            int experience = Integer.parseInt(req.getParameter("experience"));

            // Создаем новый объект достижения
            Achievement achievement = Achievement.builder()
                    .game_id(gameId)
                    .name(name)
                    .NumOfExperience(experience)
                    .build();

            // Сохраняем достижение в базе данных
            boolean isSaved = achievementRepository.save(achievement);

            if (isSaved) {
                // Если сохранение успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?success=created");
            } else {
                // Если сохранение не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=create_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при создании достижения
            resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=invalid_input");
        }
    }

    private void handleDeleteAchievement(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем ID достижения для удаления
            long achievementId = Long.parseLong(req.getParameter("achievementId"));

            // Удаляем достижение из базы данных
            boolean isDeleted = achievementRepository.delete(achievementId);

            if (isDeleted) {
                // Если удаление успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?success=deleted");
            } else {
                // Если удаление не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при удалении достижения
            resp.sendRedirect(req.getContextPath() + "/admin/achievement_redactor?error=invalid_id");
        }
    }
}