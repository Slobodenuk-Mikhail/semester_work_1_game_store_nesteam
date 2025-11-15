package ru.itis.servlets.feedbackServlets;

import ru.itis.DB.interfaceRepository.FeedbackRepository;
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

@WebServlet("/update_feedback")
public class UpdateFeedbackServlet extends HttpServlet {

    private FeedbackRepository feedbackRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        feedbackRepository = (FeedbackRepository) config.getServletContext().getAttribute("feedbackRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        if (user == null || game == null) {
            resp.sendRedirect("/game_catalog");
        }

        try {
            Feedback currentFeedback = feedbackRepository.findByUserAndGame(user.getId(), game.getId());
            if (currentFeedback != null) {
                req.setAttribute("oldFeedback", currentFeedback);
                req.setAttribute("game", game);
                req.getRequestDispatcher("/jsp/updateFeedback.jsp").forward(req, resp);
            } else {
                resp.sendRedirect("/create_feedback");
            }
        } catch (SQLException e) {
            resp.sendRedirect("/game_page?error=load_feedback_failed");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        if (user == null || game == null) {
            resp.sendRedirect("/game_catalog");
        }

        try {
            String feedbackTextParam = req.getParameter("feedbackText");
            Short markParam = Short.parseShort(req.getParameter("mark"));

            Feedback updatedFeedback = Feedback.builder()
                    .user_id(user.getId())
                    .game_id(game.getId())
                    .mark(markParam)
                    .text(feedbackTextParam.trim())
                    .build();

            boolean success = feedbackRepository.updateFeedback(updatedFeedback);
            if (success) {
                resp.sendRedirect("/game_page");
            } else {
                resp.sendRedirect("/update_feedback?error=update_failed");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
