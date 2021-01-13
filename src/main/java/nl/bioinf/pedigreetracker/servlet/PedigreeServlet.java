package nl.bioinf.pedigreetracker.servlet;

import com.google.gson.Gson;
import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.PedigreeGenerator;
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

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("Here! -- GET");
        String data = request.getParameter("data");
        System.out.println("data -- get: " + data);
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
        System.out.println("data -- post: " + data);
        PedigreeGenerator pedigreeGenerator = new PedigreeGenerator();
        System.out.println(pedigreeGenerator.createPedigree(data));

        // Add to (tmp?) database
        //addPedigree(data);
        // Calculate distances
        //calculateDisease();
        // Get the updated information
        String newData = "[{\"name\":\"m21\",\"display_name\":\"father\",\"sex\":\"M\",\"top_level\":true},{\"name\":\"f21\",\"display_name\":\"mother\",\"sex\":\"F\",\"top_level\":true},{\"name\":\"BhJS\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"ch1\",\"display_name\":\"me\",\"sex\":\"F\",\"mother\":\"f21\",\"father\":\"m21\",\"proband\":true},{\"name\":\"eZHz\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"WRoc\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"},{\"name\":\"bfTE\",\"sex\":\"M\",\"mother\":\"f21\",\"father\":\"m21\"}]";
        // Return updated tree
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(new Gson().toJson(newData));
    }

    private void addPedigree(String JSONData) {
        try {
            source.insertPedigree(JSONData);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }

}


