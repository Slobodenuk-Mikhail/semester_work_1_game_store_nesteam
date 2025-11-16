package ru.itis.servlets.adminServlets;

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

@WebServlet("/admin/game_genres_redactor")
public class GamesGenresRedactorServlet extends HttpServlet {

    private GameRepository gameRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Получаем список всех игр
            List<Game> allGames = gameRepository.findAll();
            List<String> allGenres = gameRepository.getAllGenres();

            // Для каждой игры загружаем ее жанры
            for (Game game : allGames) {
                List<String> gameGenres = gameRepository.findAllGenreOfGame(game.getId());
                // Сохраняем жанры в request attribute с уникальным ключом
                req.setAttribute("gameGenres_" + game.getId(), gameGenres);
            }

            // Устанавливаем атрибуты для передачи в JSP
            req.setAttribute("games", allGames);
            req.setAttribute("genres", allGenres);

            // Перенаправляем на JSP страницу редактора связей игр и жанров
            req.getRequestDispatcher("/jsp/admin_jsp/gamesGenresRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            // Обработка ошибок базы данных
            throw new ServletException("Ошибка доступа к базе данных", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // Определяем действие: add или remove

        if ("add".equals(action)) {
            // Обработка добавления жанра к игре
            handleAddGenre(req, resp);
        } else if ("remove".equals(action)) {
            // Обработка удаления жанра из игры
            handleRemoveGenre(req, resp);
        } else {
            // Если действие не распознано, возвращаем ошибку
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleAddGenre(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем параметры из формы добавления жанра
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String genreName = req.getParameter("genreName");
            long genreId = gameRepository.genreByName(genreName).getId();

            // Валидация данных
            if (genreName == null || genreName.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=empty_genre");
                return;
            }

            // Проверяем существование жанра
            if (!gameRepository.genreExists(genreId)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_not_found");
                return;
            }

            // Проверяем, не добавлен ли уже этот жанр к игре
            List<String> gameGenres = gameRepository.findAllGenreOfGame(gameId);
            if (gameGenres.contains(genreName)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_already_added");
                return;
            }

            // Добавляем жанр к игре
            boolean isAdded = gameRepository.addGenreToGame(gameId, genreId);

            if (isAdded) {
                // Если добавление успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?success=genre_added");
            } else {
                // Если добавление не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=add_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=invalid_input");
        }
    }

    private void handleRemoveGenre(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем параметры из формы удаления жанра
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String genreName = req.getParameter("genreName");
            long genreId = gameRepository.genreByName(genreName).getId();

            // Валидация данных
            if (genreName == null || genreName.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=empty_genre");
                return;
            }

            // Проверяем, существует ли такая связь
            List<String> gameGenres = gameRepository.findAllGenreOfGame(gameId);
            if (!gameGenres.contains(genreName)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_not_linked");
                return;
            }

            // Удаляем жанр из игры
            boolean isRemoved = gameRepository.removeGenreFromGame(gameId, genreId);

            if (isRemoved) {
                // Если удаление успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?success=genre_removed");
            } else {
                // Если удаление не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=remove_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при удалении жанра
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=invalid_input");
        }
    }
}