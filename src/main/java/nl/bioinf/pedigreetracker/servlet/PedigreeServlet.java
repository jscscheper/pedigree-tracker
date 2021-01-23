package nl.bioinf.pedigreetracker.servlet;

import com.google.gson.Gson;
import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.PedigreeConstructor;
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
import java.io.PrintWriter;
import java.util.*;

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

    private static class JsonResponse {
        String title;
        String notes;
        String data;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String pedigreeID = request.getParameter("id");
        if (pedigreeID != null) {
            //JsonResponse jsonResponse = new JsonResponse();
            //response.setContentType("application/json");
            User user = (User) session.getAttribute("user");
            //final PrintWriter writer = response.getWriter();
            PedigreeConstructor data = getPed(Integer.parseInt(pedigreeID), user.getUserID());
            String pedigree = data.getJsonData();
            //jsonResponse.title = data.getTitle();
            //jsonResponse.notes = data.getNotes();
            //jsonResponse.data = data.getJsonData();
            //Gson gson = new Gson();
            //jsonResponse.data = gson.fromJson(jsonResponse.data);
            //writer.write(gson.toJson(jsonResponse));
            //writer.flush();
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(pedigree);
        }
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());
        templateEngine.process("pedigree", ctx, response.getWriter());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pressedButton = request.getParameter("database-button");
        String data = request.getParameter("data");
        // Calculate distances
        //PedigreeGenerator buildTree = new PedigreeGenerator();
        //buildTree.start(data);
        System.out.println("Data: " + data);

        // Get the updated information
        String newData = "[{\"name\":\"m21\",\"display_name\":\"father\",\"sex\":\"M\",\"top_level\":true}," +
                "{\"name\":\"f21\",\"display_name\":\"mother\",\"sex\":\"F\",\"top_level\":true}," +
                "{\"name\":\"BhJS\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}," +
                "{\"name\":\"ch1\",\"display_name\":\"Dennis\",\"sex\":\"F\",\"mother\":\"f21\",\"father\":\"m21\",\"proband\":true}," +
                "{\"name\":\"eZHz\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}," +
                "{\"name\":\"WRoc\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}," +
                "{\"name\":\"bfTE\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}]";

        // Return new data to pedigree
        //if (pressedButton != null) {
        //    addPedigree(newData);
        //}

        System.out.println("New Data: " + newData);

        //addPedigree("my_pedigree_1", "2021-01-17", "This is my first Pedigree", newData, 1);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(newData);
    }

    private void addPedigree(String title, String date, String notes, String jsonData, int user_id) {
        try {
            source.insertPedigree(title, date, notes, jsonData, user_id);
            System.out.println("Added!");
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }

    private void updatePedigree(int pedigreeID, String title, String date, String notes, String jsonData) {
        try {
            source.updatePedigree(pedigreeID, title, date, notes, jsonData);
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

    private PedigreeConstructor getPed(int pedID, int userID) {
        try {
            System.out.println("Getting pedigree");
            return source.getPedigree(pedID, userID);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    private List<PedigreeConstructor> getAllPed(int userID) {
        try {
            List<PedigreeConstructor> allPedigrees = source.getAllPedigrees(userID);
            return allPedigrees;
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}


