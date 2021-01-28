/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;

import nl.bioinf.pedigreetracker.service.CalculateProbabilities;
import nl.bioinf.pedigreetracker.service.calc;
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

@WebServlet(name = "PedigreeServlet", urlPatterns = "/pedigree")
public class PedigreeServlet extends HttpServlet {
    private TemplateEngine templateEngine;

    @Override
    public void init() throws ServletException {
        System.out.println("[PedigreeServlet] Running no-arg init()");
        this.templateEngine = WebConfig.getTemplateEngine();
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("[PedigreeServlet] Running init(ServletConfig config)");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("[PedigreeServlet] Shutting down servlet service");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());
        templateEngine.process("pedigree", ctx, response.getWriter());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get current pedigree data
        String data = request.getParameter("data");

        // Calculate probabilities
        //CalculateProbabilities calcProb = new CalculateProbabilities();
        //calcProb.start(data);
        calc calcp = new calc();

        // Get the updated information
        String newData = "[{\"name\":\"m21\",\"display_name\":\"father\",\"sex\":\"M\",\"top_level\":true}," +
                "{\"name\":\"f21\",\"display_name\":\"mother\",\"sex\":\"F\",\"top_level\":true}," +
                "{\"name\":\"YRrs\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}," +
                "{\"name\":\"ch1\",\"display_name\":\"me\",\"sex\":\"F\",\"mother\":\"f21\",\"father\":\"m21\",\"proband\":true}]";

        // Tmp
        HttpSession session = request.getSession();
        session.setAttribute("pedData", newData);

        // Return data to pedigree
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(newData);
    }
}


