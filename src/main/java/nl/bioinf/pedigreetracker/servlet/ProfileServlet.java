/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.Pedigree;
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
import java.util.List;
import java.util.Locale;

@WebServlet(name = "ProfileServlet", urlPatterns = "/profile")
public class ProfileServlet extends HttpServlet {
    private TemplateEngine templateEngine;
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    @Override
    public void init() throws ServletException {
        System.out.println("[ProfileServlet] Running no-arg init()");
        this.templateEngine = WebConfig.getTemplateEngine();
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("[ProfileServlet] Running init(ServletConfig config)");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("[ProfileServlet] Shutting down servlet service");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());
        try {
            // Gets all pedigrees a user has made
            List<Pedigree> allPedigrees = source.getAllPedigrees(user.getUserID());
            ctx.setVariable("allUserPedigrees", allPedigrees);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        templateEngine.process("profile", ctx, response.getWriter());
    }
}
