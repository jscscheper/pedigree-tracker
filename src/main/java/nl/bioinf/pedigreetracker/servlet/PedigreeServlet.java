package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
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
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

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
        System.out.println("data: " + data);

        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        addPedigree(data);

        templateEngine.process("pedigree", ctx, response.getWriter());
    }

    private void addPedigree(String JSONData) {
        try {
            source.insertPedigree(JSONData);
        } catch (DatabaseException ex) {
            ex.printStackTrace();
        }
    }

}


