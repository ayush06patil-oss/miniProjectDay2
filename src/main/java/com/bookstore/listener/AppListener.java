package com.bookstore.listener;

import com.bookstore.model.Book;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {
    private static final AtomicInteger ACTIVE_USERS = new AtomicInteger();

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Head First Java", "Kathy Sierra", 650));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", 720));
        books.add(new Book(3, "Clean Code", "Robert C. Martin", 590));
        books.add(new Book(4, "The Pragmatic Programmer", "Andrew Hunt", 800));
        books.add(new Book(5, "Java: The Complete Reference", "Herbert Schildt", 950));
        context.setAttribute("catalogue", books);
        context.setAttribute("activeUsers", 0);
        context.setAttribute("visitCount", new AtomicInteger(0));
        context.log("BookStore application started; catalogue loaded.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        event.getServletContext().log("BookStore application stopped.");
    }

    @Override
    public void sessionCreated(HttpSessionEvent event) {
        int count = ACTIVE_USERS.incrementAndGet();
        event.getSession().getServletContext().setAttribute("activeUsers", count);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        int count = Math.max(0, ACTIVE_USERS.decrementAndGet());
        ACTIVE_USERS.set(count);
        event.getSession().getServletContext().setAttribute("activeUsers", count);
    }
}
