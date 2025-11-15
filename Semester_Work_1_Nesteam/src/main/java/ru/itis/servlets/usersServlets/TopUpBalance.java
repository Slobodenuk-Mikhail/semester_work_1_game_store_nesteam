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

@WebServlet("/top_up_balance")
public class TopUpBalance extends HttpServlet {

    private UserRepository userRepository;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userRepository = (UserRepository) config.getServletContext().getAttribute("userRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {




        req.getRequestDispatcher("/jsp/topUpBalance.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute(Keys.CURRENT_USER_KEY) == null){
            resp.sendRedirect("/signIn");
            return;
        }

        User user = (User) session.getAttribute(Keys.CURRENT_USER_KEY);
        String amountParam = req.getParameter("amountOfDeposit");

        if (amountParam == null || amountParam.trim().isEmpty()) {
            req.getRequestDispatcher("/jsp/topUpBalance.jsp").forward(req, resp);
            return;
        }

        try {
            float amountOfDeposit = Float.parseFloat(amountParam.trim());

            System.out.println("Пополняем баланс пользователя: " + user.getId());

            if (userRepository.topUpBalance(user.getId(), amountOfDeposit)){
                System.out.println("Успешно пополнили баланс!");
                User updatedUser = userRepository.findById(user.getId()).orElse(user);
                session.setAttribute(Keys.CURRENT_USER_KEY, updatedUser);
            } else {
                System.out.println("Не удалось пополнить баланс :(");
                req.setAttribute("error", "Ошибка при пополнении баланса");
                req.getRequestDispatcher("/jsp/topUpBalance.jsp").forward(req, resp);
                return;
            }

            resp.sendRedirect("/user_menu");
        }
        catch (NumberFormatException e) {
            req.getRequestDispatcher("/jsp/topUpBalance.jsp").forward(req, resp);
        }
        catch (SQLException e){
            System.out.println("Ошибка при пополнении баланса:" + e);
            req.getRequestDispatcher("/jsp/topUpBalance.jsp").forward(req, resp);
        }
    }
}
