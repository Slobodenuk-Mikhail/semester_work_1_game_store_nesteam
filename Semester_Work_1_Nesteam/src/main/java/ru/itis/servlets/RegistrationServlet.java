package ru.itis.servlets;

import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
import ru.itis.DB.dto.RegistrationForm;
import ru.itis.models.User;
import ru.itis.services.RegistrationService;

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

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {

    private RegistrationService registrationService;
    private UserRepository userRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        registrationService = (RegistrationService) config.getServletContext().getAttribute("registrationService");
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/registration.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RegistrationForm registrationForm = RegistrationForm.builder()
                .login(req.getParameter("login"))
                .email(req.getParameter("email"))
                .hashPassword(req.getParameter("hashPassword"))
                .build();
        try {
            if (registrationService.registration(registrationForm)) {
                Optional<User> userOptional = userRepository.findByLoginOrEmail(registrationForm.getLogin());
                if (userOptional.isPresent()){
                    User user = userOptional.get();
                    HttpSession session = req.getSession();
                    session.setAttribute(Keys.CURRENT_USER_KEY, user);
                    resp.sendRedirect("/user_menu");
                }

            } else {
                resp.sendRedirect("/signIn");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении пользователя", e);
        }
    }
}
