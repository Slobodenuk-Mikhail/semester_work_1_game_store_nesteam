package ru.itis.servlets.gamesServlets;

import ru.itis.DB.interfaceRepository.FeedbackRepository;
import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
import ru.itis.models.Feedback;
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
import java.util.List;
import java.util.Optional;


@WebServlet("/game_page")
public class GamePageServlet extends HttpServlet {
    private UserRepository userRepository;
    private GameRepository gameRepository;
    private FeedbackRepository feedbackRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
        feedbackRepository = (FeedbackRepository) config.getServletContext().getAttribute("feedbackRepository");

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            gameRepository.updateRating();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        HttpSession session = req.getSession();
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        if (user == null){
            try {
                Optional<Game> optionalGame = gameRepository.findById(game.getId());
                List<String> genreList = gameRepository.findAllGenreOfGame(game.getId());

                req.setAttribute("gameIsBought", false);
                req.setAttribute("genres", genreList);
                req.setAttribute("feedbackExist", false);

                if (optionalGame.isPresent()) {
                    Game newGame = optionalGame.get();
                    req.setAttribute("game", newGame);
                } else {
                    req.setAttribute("game", game);
                }

            } catch (SQLException e){
                throw new IllegalStateException(e);
            }


        }
        else {
            try {
                Optional<Game> optionalGame = gameRepository.findById(game.getId());
                boolean gameIsBought = userRepository.gameIsBought(user.getId(), game.getId());
                List<String> genreList = gameRepository.findAllGenreOfGame(game.getId());

                req.setAttribute("gameIsBought", gameIsBought);
                req.setAttribute("genres", genreList);

                if (optionalGame.isPresent()) {
                    Game newGame = optionalGame.get();
                    req.setAttribute("game", newGame);
                } else {
                    req.setAttribute("game", game);
                }
                if (gameIsBought) {
                    boolean feedbackExist = feedbackRepository.feedbackExist(user.getId(), game.getId());
                    req.setAttribute("feedbackExist", feedbackExist);
                    if (feedbackExist) {
                        Feedback feedback = feedbackRepository.findByUserAndGame(user.getId(), game.getId());
                        req.setAttribute("feedback", feedback);
                    }
                }
                req.getRequestDispatcher("/jsp/gamePage.jsp").forward(req, resp);

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }
}
