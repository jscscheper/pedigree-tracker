/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.webfilter;

import nl.bioinf.pedigreetracker.models.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 *  The AuthenticationFilter class is used to validate whether a user in logged in or not. When a user is not logged in
 *  the user is redirected to the login page.
 *
 * @author Martijn van der Werff & Dennis Scheper
 * @version 1.0
 * @since 2021-02-03
 */

@WebFilter(urlPatterns = {"/pedigree/*", "/profile/*"})
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        if (request instanceof HttpServletRequest) {
            HttpServletRequest req = ((HttpServletRequest) request);
            System.out.println("[AuthenticationFilter] Intercepted URL: " + req.getRequestURL().toString());
            final HttpSession session = req.getSession();
            User user = (User) session.getAttribute("user");
            if (user == null) {
                System.out.println("[AuthenticationFilter] STATUS: This is no authenticated user, " +
                        "you'll be redirected to '/login'");

                session.setAttribute("message", "You need to login to view this page!");
                // Establishes an URL next parameter that redirects a user to the previously requested page,
                // instead of redirecting to the standard profile page
                String nextUrl = req.getRequestURL().toString();
                String parameter = nextUrl.substring(nextUrl.lastIndexOf(':') + 6);
                ((HttpServletResponse) response).sendRedirect("/login?next=" + parameter);
            } else {
                System.out.println("[AuthenticationFilter] STATUS: User " + user.getUserName()
                        + " is successfully accepted!");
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
