package ru.itis.servlets.usersServlets;

import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
import ru.itis.models.User;
import ru.itis.services.FilesService;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Optional;

@WebServlet("/user_editor")
@MultipartConfig
public class UserEditorServlet extends HttpServlet {

    private UserRepository userRepository;
    private FilesService filesService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
        filesService = (FilesService) config.getServletContext().getAttribute("filesService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute(Keys.CURRENT_USER_KEY) == null) {
            resp.sendRedirect("/signIn");
            return;
        }

        User currentUser = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        try {
            Optional<User> userOptional = userRepository.findById(currentUser.getId());
            if (userOptional.isEmpty()) {
                resp.sendRedirect("/signIn");
                return;
            }

            User user = userOptional.get();
            String avatarUrl = getAvatarUrl(user);

            System.out.println("GET - User ID: " + user.getId() + ", Avatar ID: " + user.getAvatarId() + ", URL: " + avatarUrl);

            req.setAttribute("user", user);
            req.setAttribute("avatarUrl", avatarUrl);
            req.getRequestDispatcher("/jsp/userEditor.jsp").forward(req, resp);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute(Keys.CURRENT_USER_KEY) == null) {
            resp.sendRedirect("/signIn");
            return;
        }

        User currentUser = (User) session.getAttribute(Keys.CURRENT_USER_KEY);

        String login = req.getParameter("login");
        String email = req.getParameter("email");

        System.out.println("POST - User ID: " + currentUser.getId() + ", Current Avatar ID: " + currentUser.getAvatarId());

        try {
            // Проверяем уникальность логина и email
            if (!login.equals(currentUser.getLogin()) || !email.equals(currentUser.getEmail())) {
                Optional<User> existingUser = userRepository.findByLoginOrEmail(login);
                if (existingUser.isPresent() && existingUser.get().getId() != currentUser.getId()) {
                    req.setAttribute("error", "Логин или email уже заняты");
                    doGet(req, resp);
                    return;
                }
            }

            // Обрабатываем загрузку аватарки
            Long newAvatarId = handleAvatarUpload(req, currentUser);
            System.out.println("New Avatar ID after upload: " + newAvatarId);

            // Обновляем данные пользователя
            currentUser.setLogin(login);
            currentUser.setEmail(email);
            currentUser.setAvatarId(newAvatarId);

            System.out.println("Updating user with Avatar ID: " + currentUser.getAvatarId());

            boolean updateSuccess = userRepository.updateUser(currentUser);

            if (updateSuccess) {
                System.out.println("User updated successfully");

                // Обновляем пользователя в сессии
                Optional<User> updatedUser = userRepository.findById(currentUser.getId());
                if (updatedUser.isPresent()) {
                    session.setAttribute(Keys.CURRENT_USER_KEY, updatedUser.get());
                    System.out.println("Session updated with Avatar ID: " + updatedUser.get().getAvatarId());
                }

                resp.sendRedirect("/user_menu");
            } else {
                System.out.println("User update failed");
                req.setAttribute("error", "Ошибка обновления профиля");
                doGet(req, resp);
            }

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
            req.setAttribute("error", "Ошибка базы данных");
            doGet(req, resp);
        }
    }

    private Long handleAvatarUpload(HttpServletRequest req, User user) throws ServletException, IOException {
        Part avatarPart = req.getPart("avatar");
        Long currentAvatarId = user.getAvatarId();

        // Если файл не загружен, возвращаем текущий avatarId
        if (avatarPart == null || avatarPart.getSize() == 0) {
            System.out.println("No file uploaded, keeping current avatar: " + currentAvatarId);
            return currentAvatarId;
        }

        System.out.println("File uploaded: " + avatarPart.getSubmittedFileName() + ", size: " + avatarPart.getSize());

        try (InputStream fileStream = avatarPart.getInputStream()) {
            // Сохраняем файл и получаем его ID
            var fileInfo = filesService.saveFileToStorage(
                    fileStream,
                    avatarPart.getSubmittedFileName(),
                    avatarPart.getContentType(),
                    avatarPart.getSize());

            System.out.println("File saved with ID: " + fileInfo.getId());
            return fileInfo.getId();

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
            return currentAvatarId; // В случае ошибки оставляем старую аватарку
        }
    }

    private String getAvatarUrl(User user) {
        Long avatarId = user.getAvatarId();
        String url;

        if (avatarId == null || avatarId == 0) {
            url = "/img/default_avatar.jpg";
        } else {
            url = "/uploaded/files?id=" + avatarId;
        }

        System.out.println("Generated avatar URL: " + url);
        return url;
    }
}