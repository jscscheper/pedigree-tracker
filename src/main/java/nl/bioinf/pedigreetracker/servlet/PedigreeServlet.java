package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.models.IndividualMaker;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Locale;
import org.json.JSONObject;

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

        Locale locale = request.getLocale();
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                locale);

        System.out.println(getFormInputUser(request));

        templateEngine.process("pedigree", ctx, response.getWriter());
    }

    protected JSONObject getFormInputUser(HttpServletRequest request) {

        IndividualMaker individualMaker = new IndividualMaker(request.getParameter("FirstName"),
                request.getParameter("LastName"),
                request.getParameter("gender"),
                request.getParameter("Phenotype"),
                request.getParameter("deceased"),
                request.getParameter("Father"),
                request.getParameter("Mother"));

        JSONObject person = new JSONObject();
        person.put("firstname", individualMaker.getFirstName());
        person.put("lastname", individualMaker.getLastName());
        person.put("gender", individualMaker.getGender());
        person.put("phenotype", individualMaker.getPhenotype());
        person.put("deceased", individualMaker.getDeceased());
        person.put("mother", individualMaker.getMother());
        person.put("father", individualMaker.getFather());

        return person;
    }

}


