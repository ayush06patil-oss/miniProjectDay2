# BookStore mini-project (Servlets + Maven + Tomcat)

This project follows section 11 of the supplied Servlet PDF. It intentionally uses:
- Java 17+
- Jakarta Servlet 6.0
- Maven WAR packaging
- Apache Tomcat 10.1+
- HTML and CSS
- ServletContext for the in-memory catalogue and counters
- HttpSession for login/cart
- Cookie for remember-username
- Filters, listeners, RequestDispatcher include, web.xml and URL rewriting

No database, JSP, Spring Boot, or other framework is used.

## Demo credentials
- Username: `student`
- Password: `java123`

## Requirements
Install JDK 17 or later, Maven 3.8+, and Tomcat 10.1+.
Check in a new VS Code terminal:
```bash
java -version
mvn -version
```

## Build
Open the BookStore folder in VS Code and run:
```bash
mvn clean package
```
The deployable file will be `target/BookStore.war`.

## Run on Tomcat (Windows)
1. Copy `target\BookStore.war` into `TOMCAT_HOME\webapps`.
2. Run `TOMCAT_HOME\bin\startup.bat`.
3. Open `http://localhost:8080/BookStore/`.
4. Stop Tomcat with `TOMCAT_HOME\bin\shutdown.bat`.

On macOS/Linux, use `startup.sh` and `shutdown.sh`.

## Test
1. Open home page and note visit count / active sessions.
2. Login using the demo credentials.
3. Browse the catalogue and add books.
4. Open cart, remove a book, and check totals.
5. Checkout and confirm cart is emptied.
6. Logout.
7. Try opening `/BookStore/cart` while logged out; AuthFilter should redirect to login.
8. Try invalid login credentials.
9. Tick Remember my username, login, logout, then check whether the username is prefilled.

## Notes
- This is a learning/demo project. Credentials are hard-coded and checkout does not process payment.
- The catalogue and cart are in memory. Restarting Tomcat resets the catalogue and all sessions.
- The PDF's suggested 20-mark rubric includes servlet methods/lifecycle, web.xml and config/context, scopes and dispatcher, session/cookies/URL rewriting, filters/listeners, validation/error handling, and structure/demo.
