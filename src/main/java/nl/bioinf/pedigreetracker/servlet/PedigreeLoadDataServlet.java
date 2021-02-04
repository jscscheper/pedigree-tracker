/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import com.google.gson.Gson;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.Pedigree;
import nl.bioinf.pedigreetracker.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * A servlet that loads a specific requested pedigree from the database
 */

@WebServlet(name = "PedigreeLoadDataServlet", urlPatterns = "/pedigree/load")
public class PedigreeLoadDataServlet extends HttpServlet {
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        HttpSession session = request.getSession();
        int pedigreeID = Integer.parseInt(request.getParameter("PedID"));
        User user = (User) session.getAttribute("user");
        try {
            Pedigree data = source.getPedigree(pedigreeID, user.getUserID());
            String json = new Gson().toJson(data);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(json);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}