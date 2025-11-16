package ru.itis.servlets.adminServlets;

import ru.itis.DB.interfaceRepository.PurchaseRepository;
import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.models.Purchase;
import ru.itis.models.Game;
import ru.itis.models.User;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/purchase_redactor")
public class PurchaseRedactorServlet extends HttpServlet {

    private PurchaseRepository purchaseRepository;
    private GameRepository gameRepository;
    private UserRepository userRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        purchaseRepository = (PurchaseRepository) config.getServletContext().getAttribute("purchaseRepository");
        gameRepository = (GameRepository) config.getServletContext().getAttribute("gameRepository");
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            System.out.println("=== DEBUG PurchaseRedactorServlet: Starting doGet ===");

            // Получаем все данные для отображения
            List<Purchase> allPurchases = purchaseRepository.findAll();
            List<Game> allGames = gameRepository.findAll();
            List<User> allUsers = userRepository.findAll();

            System.out.println("Purchases count: " + allPurchases.size());
            System.out.println("Games count: " + allGames.size());
            System.out.println("Users count: " + allUsers.size());

            // Устанавливаем атрибуты для передачи в JSP
            req.setAttribute("purchases", allPurchases);
            req.setAttribute("games", allGames);
            req.setAttribute("users", allUsers);

            // Перенаправляем на JSP страницу редактора покупок
            req.getRequestDispatcher("/jsp/admin_jsp/purchaseRedactor.jsp").forward(req, resp);

        } catch (SQLException e) {
            System.out.println("=== DEBUG: SQL Exception in PurchaseRedactorServlet ===");
            e.printStackTrace();
            throw new ServletException("Ошибка доступа к базе данных", e);
        } catch (Exception e) {
            System.out.println("=== DEBUG: General Exception in PurchaseRedactorServlet ===");
            e.printStackTrace();
            throw new ServletException("Общая ошибка", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            handleAddPurchase(req, resp);
        } else if ("delete".equals(action)) {
            handleDeletePurchase(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
        }
    }

    private void handleAddPurchase(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            System.out.println("=== DEBUG: Handling add purchase ===");

            // Получаем параметры из формы
            long userId = Long.parseLong(req.getParameter("userId"));
            long gameId = Long.parseLong(req.getParameter("gameId"));

            System.out.println("User ID: " + userId + ", Game ID: " + gameId);

            // Валидация данных
            if (userId <= 0 || gameId <= 0) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=invalid_input");
                return;
            }

            // Проверяем существование пользователя и игры
            if (!userRepository.existsById(userId)) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=user_not_found");
                return;
            }

            if (!gameRepository.findById(gameId).isPresent()) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=game_not_found");
                return;
            }

            // Проверяем, не существует ли уже такая покупка
            if (purchaseRepository.existsByUserAndGame(userId, gameId)) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=purchase_already_exists");
                return;
            }

            // Создаем и сохраняем покупку
            Purchase purchase = Purchase.builder()
                    .user_id(userId)
                    .game_id(gameId)
                    .build();

            boolean isSaved = purchaseRepository.save(purchase);

            if (isSaved) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?success=purchase_added");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=add_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=invalid_input");
        }
    }

    private void handleDeletePurchase(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            System.out.println("=== DEBUG: Handling delete purchase ===");

            long purchaseId = Long.parseLong(req.getParameter("purchaseId"));
            System.out.println("Purchase ID to delete: " + purchaseId);

            // Валидация данных
            if (purchaseId <= 0) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=invalid_input");
                return;
            }

            // Проверяем существование покупки
            if (!purchaseRepository.findById(purchaseId).isPresent()) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=purchase_not_found");
                return;
            }

            // Удаляем покупку
            boolean isDeleted = purchaseRepository.delete(purchaseId);

            if (isDeleted) {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?success=purchase_deleted");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=delete_failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/purchase_redactor?error=invalid_input");
        }
    }
}