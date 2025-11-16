package ru.itis.servlets.adminServlets;

import ru.itis.DB.implementationRepository.GameRepositoryJdbcImpl;
import ru.itis.DB.interfaceRepository.GameRepository;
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

@WebServlet("/admin/game_redactor")
public class GameRedactorServlet extends HttpServlet {

    private GameRepository gameRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Game> allGames = gameRepository.findAll();
            List<String> allGenres = gameRepository.getAllGenres();

            req.setAttribute("games", allGames);
            req.setAttribute("genres", allGenres);

            req.getRequestDispatcher("/jsp/admin_jsp/gameRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Ошибка доступа к базе данных", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // Определяем действие: create или delete

        if ("create".equals(action)) {
            // Обработка создания новой игры
            handleCreateGame(req, resp);
        } else if ("delete".equals(action)) {
            // Обработка удаления игры
            handleDeleteGame(req, resp);
        } else {
            // Если действие не распознано, возвращаем ошибку
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleCreateGame(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем параметры из формы создания игры
            String name = req.getParameter("name");
            String description = req.getParameter("description");
            float price = Float.parseFloat(req.getParameter("price"));

            // Валидация данных
            if (name == null || name.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=empty_name");
                return;
            }

            if (description == null || description.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=empty_description");
                return;
            }

            if (price < 0) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=invalid_price");
                return;
            }

            // Создаем новый объект игры
            Game game = Game.builder()
                    .name(name.trim())
                    .description(description.trim())
                    .price(price)
                    .rating(0.0f) // Рейтинг по умолчанию 0
                    .build();

            // Сохраняем игру в базе данных
            boolean isSaved = gameRepository.save(game);

            if (isSaved) {
                // Если сохранение успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?success=created");
            } else {
                // Если сохранение не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=create_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при создании игры
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=invalid_input");
        }
    }

    private void handleDeleteGame(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем ID игры для удаления
            long gameId = Long.parseLong(req.getParameter("gameId"));

            // Удаляем игру из базы данных
            boolean isDeleted = gameRepository.delete(gameId);

            if (isDeleted) {
                // Если удаление успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?success=deleted");
            } else {
                // Если удаление не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при удалении игры
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=invalid_id");
        }
    }
}