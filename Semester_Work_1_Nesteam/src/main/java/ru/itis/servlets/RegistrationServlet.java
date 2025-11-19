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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {

    private RegistrationService registrationService;
    private UserRepository userRepository;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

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
        String login = req.getParameter("login");
        String email = req.getParameter("email");
        String password = req.getParameter("hashPassword");

        List<String> errors = validateRegistrationData(login, email, password);

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("login", login);
            req.setAttribute("email", email);
            req.getRequestDispatcher("/jsp/registration.jsp").forward(req, resp);
            return;
        }

        RegistrationForm registrationForm = RegistrationForm.builder()
                .login(login)
                .email(email)
                .hashPassword(password)
                .build();
        try {
            if (registrationService.registration(registrationForm)) {
                Optional<User> userOptional = userRepository.findByLoginOrEmail(registrationForm.getLogin());
                if (userOptional.isPresent()){
                    User user = userOptional.get();
                    HttpSession session = req.getSession();
                    session.setAttribute(Keys.CURRENT_USER_KEY, user);
                    session.setAttribute("authenticated", true);
                    resp.sendRedirect("/user_menu");
                }
            } else {
                errors.add("Ошибка регистрации. Возможно, пользователь с таким логином или email уже существует.");
                req.setAttribute("errors", errors);
                req.setAttribute("login", login);
                req.setAttribute("email", email);
                req.getRequestDispatcher("/jsp/registration.jsp").forward(req, resp);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении пользователя", e);
        }
    }

    private List<String> validateRegistrationData(String login, String email, String password) {
        List<String> errors = new ArrayList<>();

        if (login == null || login.trim().isEmpty()) {
            errors.add("Логин не может быть пустым");
        } else if (login.length() < 3) {
            errors.add("Логин должен содержать минимум 3 символа");
        }

        if (email == null || email.trim().isEmpty()) {
            errors.add("Email не может быть пустым");
        } else if (!EMAIL_PATTERN.matcher(email).matches()) {
            errors.add("Введите корректный email адрес");
        }

        if (password == null || password.trim().isEmpty()) {
            errors.add("Пароль не может быть пустым");
        } else if (password.length() < 6) {
            errors.add("Пароль должен содержать минимум 6 символов");
        }

        return errors;
    }
}