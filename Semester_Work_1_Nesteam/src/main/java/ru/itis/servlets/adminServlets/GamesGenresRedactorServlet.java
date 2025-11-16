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
            List<Game> allGames = gameRepository.findAll();
            List<String> allGenres = gameRepository.getAllGenres();

            for (Game game : allGames) {
                List<String> gameGenres = gameRepository.findAllGenreOfGame(game.getId());
                req.setAttribute("gameGenres_" + game.getId(), gameGenres);
            }

            req.setAttribute("games", allGames);
            req.setAttribute("genres", allGenres);

            req.getRequestDispatcher("/jsp/admin_jsp/gamesGenresRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException("Ошибка доступа к базе данных", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            handleAddGenre(req, resp);
        } else if ("remove".equals(action)) {
            handleRemoveGenre(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleAddGenre(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String genreName = req.getParameter("genreName");
            long genreId = gameRepository.genreByName(genreName).getId();

            if (genreName == null || genreName.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=empty_genre");
                return;
            }

            if (!gameRepository.genreExists(genreId)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_not_found");
                return;
            }

            List<String> gameGenres = gameRepository.findAllGenreOfGame(gameId);
            if (gameGenres.contains(genreName)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_already_added");
                return;
            }

            boolean isAdded = gameRepository.addGenreToGame(gameId, genreId);

            if (isAdded) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?success=genre_added");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=add_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=invalid_input");
        }
    }

    private void handleRemoveGenre(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long gameId = Long.parseLong(req.getParameter("gameId"));
            String genreName = req.getParameter("genreName");
            long genreId = gameRepository.genreByName(genreName).getId();

            if (genreName == null || genreName.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=empty_genre");
                return;
            }

            List<String> gameGenres = gameRepository.findAllGenreOfGame(gameId);
            if (!gameGenres.contains(genreName)) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=genre_not_linked");
                return;
            }

            boolean isRemoved = gameRepository.removeGenreFromGame(gameId, genreId);

            if (isRemoved) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?success=genre_removed");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=remove_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_genres_redactor?error=invalid_input");
        }
    }
}