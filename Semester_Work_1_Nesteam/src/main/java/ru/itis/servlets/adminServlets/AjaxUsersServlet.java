package ru.itis.servlets.adminServlets;

import com.fasterxml.jackson.databind.ObjectMapper;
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

@WebServlet("/admin/ajax/users")
public class AjaxUsersServlet extends HttpServlet {

    private RegistrationService registrationService;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void init(ServletConfig config) throws ServletException {
        registrationService = (RegistrationService) config.getServletContext().getAttribute("registrationService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<User> users = registrationService.getAll();
            String usersAsJson = objectMapper.writeValueAsString(users);
            resp.setContentType("application/json");
            resp.getWriter().println(usersAsJson);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении списка пользователей", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RegistrationForm registrationForm = objectMapper.readValue(req.getReader(), RegistrationForm.class);

        try {
            boolean isRegistered = registrationService.registration(registrationForm);

            if (isRegistered) {
                List<User> users = registrationService.getAll();
                String usersAsJson = objectMapper.writeValueAsString(users);
                resp.setContentType("application/json");
                resp.getWriter().println(usersAsJson);
            } else {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "User creation failed");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}