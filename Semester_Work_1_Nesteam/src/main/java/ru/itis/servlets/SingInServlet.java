package ru.itis.servlets;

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

@WebServlet("/signIn")
public class SingInServlet extends HttpServlet {

    UserRepository userRepository;
    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/html/signIn.html").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("hashPassword");

        try {
            if (userRepository.checkPasswordByLogin(login, password)){
                Optional<User> userOptional = userRepository.findByLoginOrEmail(login);

                if (userOptional.isPresent()) {
                    User user = userOptional.get();

                    HttpSession session = req.getSession();
                    session.setAttribute(Keys.CURRENT_USER_KEY, user);

                    System.out.println("Удалось войти!");
                    resp.sendRedirect("/user_menu");
                }

            } else {
                System.out.println("Не удалось войти");
                resp.sendRedirect("/registration");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
