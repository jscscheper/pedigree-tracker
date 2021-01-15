package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.PedigreeConstructor;
import nl.bioinf.pedigreetracker.models.PedigreeGenerator;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.crypto.Data;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import static java.time.LocalDate.now;

@WebServlet(name = "PedigreeServlet", urlPatterns = "/pedigree")
public class PedigreeServlet extends HttpServlet {
    private TemplateEngine templateEngine;
    final DatabaseInterface source = DatabaseInitializer.getDataSource();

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
        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);
        templateEngine.process("pedigree", ctx, response.getWriter());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String data = request.getParameter("data");

        // Add to (tmp?) database
        // Calculate distances
        //System.out.println(data);
        //PedigreeGenerator buildTree = new PedigreeGenerator();
        //buildTree.start(data);

        // Get the updated information
        String newData = "[{\"name\":\"m22\",\"display_name\":\"father\",\"sex\":\"M\",\"top_level\":true},{\"name\":\"f21\",\"display_name\":\"mother\",\"sex\":\"F\",\"top_level\":true},{\"name\":\"BhJS\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"ch1\",\"display_name\":\"me\",\"sex\":\"F\",\"mother\":\"f21\",\"father\":\"m21\",\"proband\":true},{\"name\":\"eZHz\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"WRoc\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"bfTE\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}]";
        // Return updated tree
        //addPedigree("poging_2", "2012-09-01", newData, 1); // Works!
        //deletePedigree(6);    // Works!
        // updatePedigree(10, "poging_3", "2009-01-01", newData); // Works!
        getPed(10); // Works!
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter();
    }

    private void addPedigree(String title, String date, String jsonData, int user_id) {
        try {
            source.insertPedigree(title, date, jsonData, user_id);
            System.out.println("Added!");
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }

    private void updatePedigree(int pedigreeID, String title, String date, String jsonData) {
        try {
            source.updatePedigree(pedigreeID, title, date, jsonData);
            System.out.println("Updated!");
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }

    private void deletePedigree(int pedigree_id) {
        try {
            source.deletePedigree(pedigree_id);
            System.out.println("Deleted");
        } catch (DatabaseException ex) {
           ex.printStackTrace();
        }
    }

    private PedigreeConstructor getPed(int pedID) {
        try {
            System.out.println("Getting pedigree");
            return source.getPedigree(pedID);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        return null;
    }

}


