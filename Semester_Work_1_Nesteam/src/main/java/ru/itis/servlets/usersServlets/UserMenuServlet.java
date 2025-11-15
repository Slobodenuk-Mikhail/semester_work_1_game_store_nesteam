package ru.itis.servlets.usersServlets;

import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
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
import java.util.Optional;

@WebServlet("/user_menu")
public class UserMenuServlet extends HttpServlet {

    private UserRepository userRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute(Keys.CURRENT_USER_KEY) == null){
            resp.sendRedirect("/signIn");
            return;
        }

        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        if (user == null){
            resp.sendRedirect("/signIn");
            return;
        }
        try {
            userRepository.updateLevel(user.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        try {
            Optional<User> newUser = userRepository.findById(user.getId());
            req.setAttribute("user", newUser.get());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/userMenu.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }
}
