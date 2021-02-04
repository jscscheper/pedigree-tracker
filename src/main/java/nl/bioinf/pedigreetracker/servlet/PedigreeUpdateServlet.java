/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * A servlet that updates a pedigree entry
 */

@WebServlet(name = "PedigreeUpdateServlet", urlPatterns = "/pedigree/update")
public class PedigreeUpdateServlet extends HttpServlet {
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        HttpSession session = request.getSession();

        int pedigreeID = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String notes = request.getParameter("notes");
        String jsonData = (String) session.getAttribute("pedData");
        User user = (User) session.getAttribute("user");

        // Set the date
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        Date date = new Date();

        try {
            source.updatePedigree(pedigreeID, title, formatter.format(date), notes, jsonData, user.getUserID());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        response.sendRedirect("/pedigree?id=" + pedigreeID);
    }
}
