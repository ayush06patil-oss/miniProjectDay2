package com.bookstore.servlet;

import com.bookstore.model.Book;
import com.bookstore.util.Html;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public class CatalogServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        String currency = getServletConfig().getInitParameter("currency");
        if (currency == null) currency = "Rs.";

        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        String base = req.getContextPath();
        out.println("<!doctype html><html><head><title>Catalogue</title><link rel='stylesheet' href='"
            + base + "/css/style.css'></head><body>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<main class='container'><div class='page-heading'><p class='eyebrow'>THE COLLECTION</p>"
            + "<h1>Book catalogue</h1><p>Choose a book and add it to your cart.</p></div><div class='book-grid'>");
        for (Book book : books) {
            String addUrl = resp.encodeURL(base + "/cart?action=add&id=" + book.getId());
            out.println("<article class='book-card'><div class='book-cover'>BOOK " + book.getId()
                + "</div><div class='book-info'><h2>" + Html.escape(book.getTitle())
                + "</h2><p>by " + Html.escape(book.getAuthor()) + "</p><strong>"
                + Html.escape(currency) + " " + String.format(java.util.Locale.US, "%.2f", book.getPrice())
                + "</strong><a class='button' href='" + addUrl + "'>Add to cart</a></div></article>");
        }
        out.println("</div></main></body></html>");
    }
}
