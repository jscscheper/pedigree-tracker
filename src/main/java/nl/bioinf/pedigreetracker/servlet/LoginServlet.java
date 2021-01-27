/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.User;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Locale;

@WebServlet(name = "LoginServlet", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private TemplateEngine templateEngine;
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    @Override
    public void init() throws ServletException {
        System.out.println("[LoginServlet] Running no-arg init()");
        this.templateEngine = WebConfig.getTemplateEngine();
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("[LoginServlet] Running init(ServletConfig config)");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("[LoginServlet] Shutting down servlet service");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String user = request.getParameter("username");
        String password = request.getParameter("password");

        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        HttpSession session = request.getSession();
        String nextPage;

        if (session.getAttribute("user") == null) {
            User userAuthenticated = authenticate(user, password);
            if (userAuthenticated != null) {
                session.setAttribute("user", new User(userAuthenticated.getUserID(),
                                                            userAuthenticated.getUserName(),
                                                            userAuthenticated.getEmail(),
                                                            userAuthenticated.getRole()));
                nextPage = "profile";
                response.sendRedirect("/profile");
            } else {
                ctx.setVariable("message", "Combination of username and password is incorrect.");
                ctx.setVariable("message_type", "error");
                nextPage = "login";
            }
        } else {
            nextPage = "login";
        }
        templateEngine.process(nextPage, ctx, response.getWriter());
    }

    private User authenticate(String userName, String password) {
        try {
            return source.getUser(userName, password);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        // Return statement is needed here, even if it does not do anything.
        return null;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String message = "";

        if (session.getAttribute("message") != null) {
            message = session.getAttribute("message").toString();
        }

        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        ctx.setVariable("message", message);
        ctx.setVariable("message_type", "info");

        templateEngine.process("login", ctx, response.getWriter());
    }
}
