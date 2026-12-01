package com.bookstore.servlet;

import com.bookstore.model.Book;
import com.bookstore.util.Html;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        double total = 0;

        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        String base = req.getContextPath();
        out.println("<!doctype html><html><head><title>Checkout</title><link rel='stylesheet' href='"
            + base + "/css/style.css'></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<main class='container'><section class='success-panel'><p class='eyebrow'>ORDER SUMMARY</p>"
            + "<h1>Thank you for shopping!</h1>");
        if (cart.isEmpty()) {
            out.println("<p>Your cart is empty. No order was placed.</p>");
        } else {
            out.println("<p>This is a demo checkout. No payment is collected.</p><ul class='summary-list'>");
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                Book book = books.stream().filter(b -> b.getId() == entry.getKey()).findFirst().orElse(null);
                if (book == null) continue;
                double subtotal = book.getPrice() * entry.getValue();
                total += subtotal;
                out.println("<li><span>" + Html.escape(book.getTitle()) + " × " + entry.getValue()
                    + "</span><strong>" + Html.money(subtotal) + "</strong></li>");
            }
            out.println("</ul><h2 class='grand-total'>Total: " + Html.money(total) + "</h2>");
            cart.clear();
        }
        out.println("<a class='button' href='" + base + "/catalog'>Continue shopping</a></section></main></body></html>");
    }
}
