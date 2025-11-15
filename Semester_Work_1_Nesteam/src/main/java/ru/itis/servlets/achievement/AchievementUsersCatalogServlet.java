package ru.itis.servlets.achievement;

import ru.itis.DB.interfaceRepository.AchievementRepository;
import ru.itis.Keys;
import ru.itis.models.Achievement;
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

@WebServlet("/achievement_users_catalog")
public class AchievementUsersCatalogServlet extends HttpServlet {
    AchievementRepository achievementRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        achievementRepository = (AchievementRepository) config.getServletContext().getAttribute("achievementRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);
        if (user == null){
            resp.sendRedirect("/signIn");
            return;
        }
        try {
            List<Achievement> achievementList = achievementRepository.getAllUsersAchievement(user.getId());
            req.setAttribute("achievements", achievementList);
            req.getRequestDispatcher("/jsp/achievementUsersCatalog.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }
}
