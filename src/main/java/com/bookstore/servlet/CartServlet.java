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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        String action = req.getParameter("action");

        if ("add".equals(action) || "remove".equals(action)) {
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                boolean exists = findBook(id) != null;
                if (!exists) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Book not found");
                    return;
                }
                if ("add".equals(action)) cart.merge(id, 1, Integer::sum);
                else cart.remove(id);
                resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/cart"));
                return;
            } catch (NumberFormatException ex) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid book id");
                return;
            }
        }

        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        String base = req.getContextPath();
        out.println("<!doctype html><html><head><title>Your cart</title><link rel='stylesheet' href='"
            + base + "/css/style.css'></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<main class='container'><div class='page-heading'><p class='eyebrow'>READY WHEN YOU ARE</p>"
            + "<h1>Your shopping cart</h1></div>");
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        double total = 0;
        if (cart.isEmpty()) {
            out.println("<section class='empty-state'><h2>Your cart is empty</h2><p>Browse the catalogue to add books.</p>"
                + "<a class='button' href='" + base + "/catalog'>Browse books</a></section>");
        } else {
            out.println("<div class='table-wrap'><table><tr><th>Book</th><th>Price</th><th>Quantity</th><th>Subtotal</th><th></th></tr>");
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                Book book = books.stream().filter(b -> b.getId() == entry.getKey()).findFirst().orElse(null);
                if (book == null) continue;
                int qty = entry.getValue();
                double subtotal = book.getPrice() * qty;
                total += subtotal;
                out.println("<tr><td>" + Html.escape(book.getTitle()) + "</td><td>" + Html.money(book.getPrice())
                    + "</td><td>" + qty + "</td><td>" + Html.money(subtotal) + "</td><td><a class='text-link' href='"
                    + resp.encodeURL(base + "/cart?action=remove&id=" + book.getId()) + "'>Remove</a></td></tr>");
            }
            out.println("</table></div><div class='cart-total'><strong>Total: " + Html.money(total)
                + "</strong><a class='button' href='" + resp.encodeURL(base + "/checkout")
                + "'>Checkout</a></div>");
        }
        out.println("</main></body></html>");
    }

    @SuppressWarnings("unchecked")
    private Book findBook(int id) {
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
    }
}
