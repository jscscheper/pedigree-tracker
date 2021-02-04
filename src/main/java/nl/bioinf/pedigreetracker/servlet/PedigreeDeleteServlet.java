/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * A servlet that deletes a pedigree entry from the database
 */

@WebServlet(name = "PedigreeDeleteServlet", urlPatterns = "/pedigree/delete")
public class PedigreeDeleteServlet extends HttpServlet {
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        int pedigreeID = Integer.parseInt(request.getParameter("id"));
        try {
            source.deletePedigree(pedigreeID);
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        response.sendRedirect("/profile");
    }
}
