package com.bookstore.servlet;

import com.bookstore.util.Html;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/header")
public class HeaderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String user = session == null ? "Guest" : (String) session.getAttribute("user");
        String base = req.getContextPath();
        resp.getWriter().println("<header class='topbar'><a class='brand' href='" + base
            + "/catalog'>BookStore</a><nav><span>Hello, " + Html.escape(user)
            + "</span><a href='" + resp.encodeURL(base + "/catalog")
            + "'>Catalogue</a><a href='" + resp.encodeURL(base + "/cart")
            + "'>Cart</a><a href='" + resp.encodeURL(base + "/logout")
            + "'>Logout</a></nav></header>");
    }
}
