package nl.bioinf.pedigreetracker.webfilter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/pedigree/*", "/profile/*"})
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        if (request instanceof HttpServletRequest) {
            HttpServletRequest req = ((HttpServletRequest) request);
            System.out.println("[AuthenticationFilter] Intercepted URL: " + req.getRequestURL().toString());
            final HttpSession session = req.getSession();
            if (session.getAttribute("user") == null) {
                System.out.println("[AuthenticationFilter] STATUS: This is no authenticated user, you'll be redirected to '/login'");
                // This is not working too great at this moment! Adjustment is needed.
                session.setAttribute("message", "You need to login to view this page!");
                ((HttpServletResponse) response).sendRedirect("/login");
            } else {
                System.out.println("[AuthenticationFilter] STATUS: User " + session.getAttribute("user")
                        + " successfully accepted!");
                try {
                    chain.doFilter(request, response);
                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    @Override
    public void destroy(){}
}
