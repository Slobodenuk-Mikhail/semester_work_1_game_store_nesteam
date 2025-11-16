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
        String action = req.getParameter("action");

        if ("create".equals(action)) {
            handleCreateGame(req, resp);
        } else if ("delete".equals(action)) {
            handleDeleteGame(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleCreateGame(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String name = req.getParameter("name");
            String description = req.getParameter("description");
            float price = Float.parseFloat(req.getParameter("price"));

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

            Game game = Game.builder()
                    .name(name.trim())
                    .description(description.trim())
                    .price(price)
                    .rating(0.0f)
                    .build();

            boolean isSaved = gameRepository.save(game);

            if (isSaved) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?success=created");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=create_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=invalid_input");
        }
    }

    private void handleDeleteGame(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long gameId = Long.parseLong(req.getParameter("gameId"));

            boolean isDeleted = gameRepository.delete(gameId);

            if (isDeleted) {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?success=deleted");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/game_redactor?error=invalid_id");
        }
    }
}