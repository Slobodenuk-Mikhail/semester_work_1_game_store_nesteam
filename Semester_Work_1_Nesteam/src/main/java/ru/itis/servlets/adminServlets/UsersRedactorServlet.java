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

            // Устанавливаем атрибуты для передачи в JSP
            req.setAttribute("users", allUsers);

            // Перенаправляем на JSP страницу редактора пользователей
            req.getRequestDispatcher("/jsp/admin_jsp/usersRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            // Обработка ошибок базы данных
            throw new RuntimeException("Ошибка при получении списка пользователей", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // Определяем действие: create или delete

        if ("create".equals(action)) {
            // Обработка создания нового пользователя через RegistrationService
            handleCreateUser(req, resp);
        } else if ("delete".equals(action)) {
            // Обработка удаления пользователя
            handleDeleteUser(req, resp);
        } else {
            // Если действие не распознано, возвращаем ошибку
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleCreateUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем параметры из формы создания пользователя
            String login = req.getParameter("login");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String confirmPassword = req.getParameter("confirmPassword");

            // Простая валидация данных
            if (login == null || login.trim().isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=empty_login");
                return;
            }

            // Улучшенная валидация email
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

            // Используем RegistrationService для создания пользователя
            boolean isRegistered = registrationService.registration(registrationForm);

            if (isRegistered) {
                // Если регистрация успешна, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?success=created");
            } else {
                // Если регистрация не удалась (пользователь уже существует), перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=user_exists");
            }

        } catch (Exception e) {
            // Обработка ошибок при создании пользователя
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=invalid_input");
        }
    }

    private void handleDeleteUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Получаем ID пользователя для удаления
            long userId = Long.parseLong(req.getParameter("userId"));

            // Удаляем пользователя из базы данных
            boolean isDeleted = userRepository.delete(userId);

            if (isDeleted) {
                // Если удаление успешно, перенаправляем с сообщением об успехе
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?success=deleted");
            } else {
                // Если удаление не удалось, перенаправляем с сообщением об ошибке
                resp.sendRedirect(req.getContextPath() + "/admin/user_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            // Обработка ошибок при удалении пользователя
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