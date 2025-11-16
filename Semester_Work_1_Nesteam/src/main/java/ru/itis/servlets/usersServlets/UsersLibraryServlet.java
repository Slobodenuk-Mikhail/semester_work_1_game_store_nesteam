package ru.itis.servlets.usersServlets;

import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
import ru.itis.models.Game;
import ru.itis.models.User;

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

@WebServlet("/user_library")
public class UsersLibraryServlet extends HttpServlet {

    private UserRepository userRepository;
    private GameRepository gameRepository;


    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);
        Long userId = user.getId();

        try {
            boolean isFiltered = Objects.equals(req.getParameter("isFiltered"), "true");
            List<Long> gameIdList = userRepository.giveAllGameIdByUserId(userId);
            List<Game> gameList = new ArrayList<>();

            // Загружаем все игры пользователя
            for (Long gameId : gameIdList) {
                Optional<Game> optionalGame = gameRepository.findById(gameId);
                optionalGame.ifPresent(gameList::add);
            }

            // Применяем фильтры если нужно
            if (isFiltered) {
                // Получаем выбранные жанры
                String[] genreArray = req.getParameterValues("genreList");
                List<String> genreList = new ArrayList<>();
                if (genreArray != null) {
                    for (String genre : genreArray) {
                        genreList.add(genre);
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
                    List<Game> filteredByGenre = new ArrayList<>();
                    for (Game game : gameList) {
                        List<String> gameGenres = gameRepository.findAllGenreOfGame(game.getId());
                        boolean hasAllGenres = gameGenres.containsAll(genreList);
                        if (hasAllGenres) {
                            filteredByGenre.add(game);
                        }
                    }
                    gameList = filteredByGenre;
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
                req.setAttribute("minRating", minRating);
            }

            // Получаем все доступные жанры для фильтра
            List<String> allGenres = gameRepository.getAllGenres();

            req.setAttribute("gameLibrary", gameList);
            req.setAttribute("allGenres", allGenres);
            req.getRequestDispatcher("/jsp/userLibrary.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String gameIdParam = req.getParameter("gameId");

        if (gameIdParam == null || gameIdParam.trim().isEmpty()) {
            System.out.println("Пустой gameId, перенаправляем в библиотеку");
            resp.sendRedirect("/user_library");
            return;
        }

        try {
            long gameId = Long.parseLong(gameIdParam);
            Optional<Game> newGame = gameRepository.findById(gameId);
            if (newGame.isPresent()){
                HttpSession session = req.getSession();
                session.setAttribute(Keys.CURRENT_GAME_KEY, newGame.get());
            }
            resp.sendRedirect("/game_page");

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: " + e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
