/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.Role;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.crypto.Data;
import java.io.IOException;
import java.util.Locale;

import static nl.bioinf.pedigreetracker.models.Role.USER;


@WebServlet(name = "RegisterServlet", urlPatterns = "/register")
public class RegisterServlet extends HttpServlet {
    private TemplateEngine templateEngine;
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    @Override
    public void init() throws ServletException {
        System.out.println("[RegisterServlet] Running no-arg init()");
        this.templateEngine = WebConfig.getTemplateEngine();
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("[RegisterServlet] Running init(ServletConfig config)");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("[RegisterServlet] Shutting down servlet service");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        // Define some variables.

        templateEngine.process("register", ctx, response.getWriter());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Pickup essential parameters
        String user = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String passwordConfirm = request.getParameter("passwordConfirm");

        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        HttpSession session = request.getSession();
        String nextPage;

        if (session.isNew() || session.getAttribute("user")  == null) {
            boolean uniqueUser = checkUser(user, password, passwordConfirm, email);
            if(uniqueUser) {
                addUser(user, password, email, Role.USER);
                nextPage = "home";
            } else {
                nextPage = "register";
                session.setAttribute("message", "User " + user + "already exists!");
            }
        } else {
            nextPage = "home";
        }
        templateEngine.process(nextPage, ctx, response.getWriter());
    }

    private boolean checkUser(String userName, String password, String passwordConfirm, String email) {
        try {
            return source.checkUser(userName, email) && password.equals(passwordConfirm);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        // Has to be deleted, but no solution has been found yet!
        return true;
    }

    private void addUser(String userName, String password, String email, Role role) {
        try {
            source.insertUser(userName, password, email, role);
            System.out.println("User " + userName + " is added successfully!");
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }
}