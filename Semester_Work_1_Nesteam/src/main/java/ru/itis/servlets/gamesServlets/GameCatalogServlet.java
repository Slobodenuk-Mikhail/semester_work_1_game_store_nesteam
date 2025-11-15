package ru.itis.servlets.gamesServlets;

import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.Keys;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@WebServlet("/game_catalog")
public class GameCatalogServlet extends HttpServlet {
    private GameRepository gameRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            gameRepository.updateRating();
            boolean isFiltered = Objects.equals(req.getParameter("isFiltered"), "true");
            List<Game> gameList;
            if (isFiltered){
                // Получаем выбранные жанры
                String[] genreArray = req.getParameterValues("genreList");
                List<String> genreList = new ArrayList<>();
                if (genreArray != null) {
                    for (String genre : genreArray) {
                        genreList.add(genre);
                    }
                }

                // Получаем максимальную цену
                String maxPriceParam = req.getParameter("maxPrice");
                float maxPrice = 100.0f; // значение по умолчанию
                if (maxPriceParam != null && !maxPriceParam.trim().isEmpty()) {
                    try {
                        maxPrice = Float.parseFloat(maxPriceParam);
                    } catch (NumberFormatException e) {
                        maxPrice = 100.0f;
                    }
                }

                // Получаем минимальный рейтинг
                String minRatingParam = req.getParameter("minRating");
                float minRating = 0.0f; // значение по умолчанию
                if (minRatingParam != null && !minRatingParam.trim().isEmpty()) {
                    try {
                        minRating = Float.parseFloat(minRatingParam);
                    } catch (NumberFormatException e) {
                        minRating = 0.0f;
                    }
                }

                // Фильтруем по жанрам
                if (!genreList.isEmpty()) {
                    gameList = gameRepository.filterGameByGenre(genreList);
                } else {
                    gameList = gameRepository.findAll();
                }

                // Фильтруем по цене
                if (maxPrice < 100.0f) {
                    List<Game> filteredByPrice = new ArrayList<>();
                    for (Game game : gameList) {
                        if (game.getPrice() <= maxPrice) {
                            filteredByPrice.add(game);
                        }
                    }
                    gameList = filteredByPrice;
                }

                // Фильтруем по рейтингу
                if (minRating > 0.0f) {
                    List<Game> filteredByRating = new ArrayList<>();
                    for (Game game : gameList) {
                        if (game.getRating() >= minRating) {
                            filteredByRating.add(game);
                        }
                    }
                    gameList = filteredByRating;
                }

                // Передаем параметры фильтрации обратно в JSP
                req.setAttribute("selectedGenres", genreList);
                req.setAttribute("maxPrice", maxPrice);
                req.setAttribute("minRating", minRating);

            } else {
                gameList = gameRepository.findAll();
            }

            // Получаем все доступные жанры для фильтра
            List<String> allGenres = gameRepository.getAllGenres();

            req.setAttribute("gameCatalog", gameList);
            req.setAttribute("allGenres", allGenres);
            req.getRequestDispatcher("/jsp/gameCatalog.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String gameIdParam = req.getParameter("gameId");
        if (gameIdParam == null || gameIdParam.trim().isEmpty()) {
            return;
        }

        try {
            Long gameId = Long.parseLong(gameIdParam);
            Optional<Game> gameOptional = gameRepository.findById(gameId);

            if (gameOptional.isPresent()) {
                Game game = gameOptional.get();

                HttpSession session = req.getSession();
                session.setAttribute(Keys.CURRENT_GAME_KEY, game);

                System.out.println("✅ Игра выбрана: " + game.getName());
                resp.sendRedirect("/game_page");
            } else {
                System.out.println("❌ Игра не найдена");
            }
        } catch (NumberFormatException | SQLException e) {
            System.out.println("❌ Ошибка: " + e.getMessage());
        }
    }
}