package ru.itis.filters;

import ru.itis.Keys;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class AuthFilter implements Filter {

    private List<String> publicPaths = Arrays.asList(
            "/signIn",
            "/registration",
            "/game_catalog",
            "/mainMenu"
    );

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession(false); // false - не создавать новую сессию

        String path = request.getServletPath();

        System.out.println("=== AUTH FILTER ===");
        System.out.println("Path: " + path);
        System.out.println("Session: " + session);

        // Проверяем, является ли путь публичным (ВНЕ зависимости от session)
        boolean isPublicPath = false;
        for (String publicPath : publicPaths) {
            if (path.startsWith(publicPath)) {
                isPublicPath = true;
                break;
            }
        }

        // Дополнительно разрешаем корневой путь
        if (path.equals("/") || path.equals("")) {
            isPublicPath = true;
        }

        System.out.println("Is public path: " + isPublicPath);

        // Если путь публичный - пропускаем (ДАЖЕ ЕСЛИ session == null)
        if (isPublicPath) {
            System.out.println("Public path - allowing access");
            filterChain.doFilter(request, response);
            return;
        }

        // Если путь защищенный - проверяем авторизацию
        boolean isAuthenticated = session != null &&
                session.getAttribute("authenticated") != null &&
                (Boolean) session.getAttribute("authenticated") &&
                session.getAttribute(Keys.CURRENT_USER_KEY) != null;

        System.out.println("Is authenticated: " + isAuthenticated);

        if (isAuthenticated) {
            System.out.println("User authenticated - allowing access");
            filterChain.doFilter(request, response);
        } else {
            System.out.println("User not authenticated - redirecting to signIn");
            response.sendRedirect(request.getContextPath() + "/signIn");
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void destroy() {}
}