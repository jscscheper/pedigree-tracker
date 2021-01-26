package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "PedigreeUpdateServlet", urlPatterns = "/pedigree/update")
public class PedigreeUpdateServlet extends HttpServlet {
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        int pedigreeID = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String notes = request.getParameter("notes");
        String jsonData = request.getParameter("data");

        // Set the date
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        Date date = new Date();

        try {
            // Add User?
            source.updatePedigree(pedigreeID, title, formatter.format(date), notes, jsonData);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
