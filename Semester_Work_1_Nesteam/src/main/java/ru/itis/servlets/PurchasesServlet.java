package ru.itis.servlets;

import ru.itis.DB.interfaceRepository.PurchaseRepository;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.Keys;
import ru.itis.models.Game;
import ru.itis.models.Purchase;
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

@WebServlet("/purchase")
public class PurchasesServlet extends HttpServlet {

    private UserRepository userRepository;
    private PurchaseRepository purchaseRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
        purchaseRepository = (PurchaseRepository) config.getServletContext().getAttribute("purchaseRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);

        req.setAttribute("user", user);
        req.setAttribute("game", game);
        req.getRequestDispatcher("/jsp/purchase.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);
        Game game = (Game) session.getAttribute(Keys.CURRENT_GAME_KEY);


        if (user == null) {
            resp.sendRedirect("/signIn");
            return;
        }

        if (game == null) {
            resp.sendRedirect("/game_catalog");
            return;
        }

        try {
            if (user.getBalance() >= game.getPrice()) {
                boolean balanceReduced = userRepository.reduceBalance(user.getId(), game.getPrice());

                if (balanceReduced) {
                    boolean gameAdded = purchaseRepository.save(
                            Purchase.builder()
                                    .user_id(user.getId())
                                    .game_id(game.getId())
                            .build()
                    );

                    if (gameAdded) {
                        System.out.println("Покупка успешна!");

                        User updatedUser = userRepository.findById(user.getId()).orElse(user);
                        session.setAttribute(Keys.CURRENT_USER_KEY, updatedUser);

                        resp.sendRedirect("/user_library");
                        return;
                    } else {
                        System.out.println("Ошибка добавления игры в библиотеку");
                    }
                } else {
                    System.out.println("Ошибка списания средств");
                }
            } else {
                System.out.println("Недостаточно средств");
                resp.sendRedirect("/top_up_balance");
                return;
            }

            resp.sendRedirect("/game_page");

        } catch (SQLException e) {
            System.out.println("Ошибка покупки: " + e);
            throw new IllegalStateException(e);
        }


    }
}
