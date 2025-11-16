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
        HttpSession session = request.getSession(false);

        String path = request.getServletPath();

        boolean isPublicPath = false;
        for (String publicPath : publicPaths) {
            if (path.startsWith(publicPath)) {
                isPublicPath = true;
                break;
            }
        }

        if (path.equals("/") || path.equals("")) {
            isPublicPath = true;
        }

        if (isPublicPath) {
            filterChain.doFilter(request, response);
            return;
        }

        boolean isAuthenticated = session != null &&
                session.getAttribute("authenticated") != null &&
                (Boolean) session.getAttribute("authenticated") &&
                session.getAttribute(Keys.CURRENT_USER_KEY) != null;

        if (isAuthenticated) {
            filterChain.doFilter(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/signIn");
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void destroy() {}
}