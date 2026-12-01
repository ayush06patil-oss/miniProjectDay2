package com.bookstore.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        AtomicInteger visits = (AtomicInteger) getServletContext().getAttribute("visitCount");
        int visitCount = visits.incrementAndGet();
        Object active = getServletContext().getAttribute("activeUsers");

        resp.setContentType("text/html;charset=UTF-8");
        String base = req.getContextPath();
        resp.getWriter().println("<!doctype html><html><head><title>BookStore</title>"
            + "<link rel='stylesheet' href='" + base + "/css/style.css'></head><body>"
            + "<main class='hero'><nav class='nav'><b>BookStore</b><a href='" + base
            + "/login.html'>Login</a></nav><section class='hero-content'>"
            + "<p class='eyebrow'>YOUR NEXT GREAT READ</p><h1>Find your next favourite book.</h1>"
            + "<p>Explore our collection of programming and technology books.</p>"
            + "<a class='button' href='" + base + "/login.html'>Get started</a></section>"
            + "<section class='stats'><div><strong>" + active + "</strong><span>Active sessions</span></div>"
            + "<div><strong>" + visitCount + "</strong><span>Home page visits</span></div></section>"
            + "</main></body></html>");
    }
}
