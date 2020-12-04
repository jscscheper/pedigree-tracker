package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.models.IndividualMaker;
import nl.bioinf.pedigreetracker.models.InstanceMaker;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "PedigreeServlet", urlPatterns = "/pedigree", loadOnStartup = 1)
public class PedigreeServlet extends HttpServlet {
    @Override
    public void init() throws ServletException {
        final ServletContext servletContext = this.getServletContext();
        WebConfig.createTemplateEngine(servletContext);
    }

    private static final long serialVersionUID = 1L;
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        process(request, response);
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        process(request, response);
    }

    public void process(HttpServletRequest request, HttpServletResponse response) throws IOException {
        WebConfig.configureResponse(response);
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());

        ctx.setVariable("individuals", InstanceMaker.getAllIndividuals());

        WebConfig.createTemplateEngine(getServletContext())
                .process("pedigree", ctx, response.getWriter());
    }
}

