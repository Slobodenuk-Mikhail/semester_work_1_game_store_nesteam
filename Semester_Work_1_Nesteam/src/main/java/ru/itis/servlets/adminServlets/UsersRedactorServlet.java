package ru.itis.servlets.adminServlets;

import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.DB.dto.RegistrationForm;
import ru.itis.models.User;
import ru.itis.services.RegistrationService;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;

@WebServlet("/admin/user_redactor")
public class UsersRedactorServlet extends HttpServlet {

    private RegistrationService registrationService;
    private UserRepository userRepository;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
        registrationService = (RegistrationService) config.getServletContext().getAttribute("registrationService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<User> allUsers = userRepository.findAll();
            req.setAttribute("users", allUsers);
            req.getRequestDispatcher("/jsp/admin_jsp/usersRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении списка пользователей", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("create".equals(action)) {
            handleCreateUser(req, resp);
        } else if ("delete".equals(action)) {
            handleDeleteUser(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleCreateUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String login = req.getParameter("login");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String confirmPassword = req.getParameter("confirmPassword");

            if (login == null || login.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=empty_login");
                return;
            }

            if (email == null || email.trim().isEmpty() || !isValidEmail(email)) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=invalid_email");
                return;
            }

            if (password == null || password.length() < 6) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=password_short");
                return;
            }

            if (!password.equals(confirmPassword)) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=password_mismatch");
                return;
            }

            RegistrationForm registrationForm = RegistrationForm.builder()
                    .login(login)
                    .email(email)
                    .hashPassword(password)
                    .build();

            boolean isRegistered = registrationService.registration(registrationForm);

            if (isRegistered) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?success=created");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=user_exists");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=invalid_input");
        }
    }

    private void handleDeleteUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            long userId = Long.parseLong(req.getParameter("userId"));
            boolean isDeleted = userRepository.delete(userId);

            if (isDeleted) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?success=deleted");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=invalid_id");
        }
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
}