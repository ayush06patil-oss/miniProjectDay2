package com.bookstore.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.LinkedHashMap;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("student".equals(username) && "java123".equals(password)) {
            HttpSession session = req.getSession();
            req.changeSessionId();
            session.setAttribute("user", username);
            session.setAttribute("cart", new LinkedHashMap<Integer, Integer>());

            if (req.getParameter("remember") != null) {
                Cookie cookie = new Cookie("savedUser", username);
                cookie.setMaxAge(7 * 24 * 60 * 60);
                cookie.setHttpOnly(true);
                cookie.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath());
                resp.addCookie(cookie);
            } else {
                Cookie cookie = new Cookie("savedUser", "");
                cookie.setMaxAge(0);
                cookie.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath());
                resp.addCookie(cookie);
            }
            resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/catalog"));
        } else {
            resp.sendRedirect(req.getContextPath() + "/login.html?error=invalid");
        }
    }
}
