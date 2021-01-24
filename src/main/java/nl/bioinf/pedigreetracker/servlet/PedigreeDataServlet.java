package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "PedigreeFetcherServlet", urlPatterns = "/pedigree/load")
public class PedigreeDataServlet extends HttpServlet {
    final DatabaseInterface source = DatabaseInitializer.getDataSource();
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // load data from database and put it into a json, then give it to the pedigree!
    }
}