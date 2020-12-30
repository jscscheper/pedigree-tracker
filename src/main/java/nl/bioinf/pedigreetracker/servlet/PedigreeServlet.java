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
import nl.bioinf.pedigreetracker.models.ToJSON;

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

        //IndividualMaker person = new IndividualMaker(Integer.parseInt(request.getParameter("key")),
        //        request.getParameter("name"),
        //        request.getParameter("sex"),
         //       Integer.parseInt(request.getParameter("indexMother")),
        //        Integer.parseInt(request.getParameter("indexFather")),
        //        Integer.parseInt(request.getParameter("indexWife")),
        //        Integer.parseInt(request.getParameter("indexHusband")),
        //        request.getParameter("attributes").toCharArray());

        //System.out.println(ToJSON.buildJSON(person));

        templateEngine.process("pedigree", ctx, response.getWriter());
    }
}


