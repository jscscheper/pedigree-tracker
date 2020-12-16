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
<<<<<<< HEAD
import java.util.Map;

import org.json.JSONObject;
=======
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88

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

        System.out.println(getFormInputUser(request).getDeceased());

<<<<<<< HEAD
        //First person JSON object created
        JSONObject firstPerson = new JSONObject();
        firstPerson.put("firstname", FirstName);
        firstPerson.put("lastname", LastName);

        Map<String, Object> namesMap = new HashMap<String, Object>();
        namesMap.put("firstname", FirstName);
        namesMap.put("lastname", LastName);
=======
        templateEngine.process("pedigree", ctx, response.getWriter());
    }
>>>>>>> c9a9716195d799eb4eb236db919c41625949ed88

    protected IndividualMaker getFormInputUser(HttpServletRequest request) {

        IndividualMaker individualMaker = new IndividualMaker(request.getParameter("FirstName"),
                request.getParameter("LastName"),
                request.getParameter("gender"),
                request.getParameter("Phenotype"),
                request.getParameter("deceased"),
                request.getParameter("Mother"),
                request.getParameter("Father"));

        return individualMaker;
    }

}


