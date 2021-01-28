/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.servlet;

import nl.bioinf.pedigreetracker.config.WebConfig;
import nl.bioinf.pedigreetracker.database.DatabaseException;
import nl.bioinf.pedigreetracker.database.DatabaseInitializer;
import nl.bioinf.pedigreetracker.database.DatabaseInterface;
import nl.bioinf.pedigreetracker.models.User;
import nl.bioinf.pedigreetracker.service.FileHandler;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

@WebServlet(name = "FileUploadServlet", urlPatterns = "/pedigree/data-upload")
public class FileUploadServlet extends HttpServlet {
    private TemplateEngine templateEngine;
    private String uploadDir;

    @Override
    public void init() throws ServletException {
        System.out.println("[FileUploadServlet] Running no-arg init()");
        this.templateEngine = WebConfig.getTemplateEngine();
        this.uploadDir = getInitParameter("upload_dir");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("[FileUploadServlet] Running init(ServletConfig config)");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("[FileUploadServlet] Shutting down servlet service");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());
        templateEngine.process("fileupload", ctx, response.getWriter());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String message = "";
        String title = request.getParameter("title");
        String notes = request.getParameter("notes");
        User user = (User) session.getAttribute("user");

        File fileSaveDir = new File(this.uploadDir);
        if (! fileSaveDir.exists()) {
            throw new IllegalStateException("Upload dir does not exist: " + this.uploadDir);
        }

        String fileName;
        for (Part part : request.getParts()) {
            if (part.getName().equals("fileData")) {
                String extension = "";
                fileName = part.getSubmittedFileName();
                int i = fileName.lastIndexOf('.');
                if (i > 0) {
                    extension = fileName.substring(i + 1);
                }
                if (extension.equals("txt")) {
                    String wholeLocation = this.uploadDir + File.separator + fileName;
                    part.write(wholeLocation);
                    FileHandler handler = new FileHandler();
                    handler.SaveToDB(title, notes, wholeLocation, user.getUserID());
                    message = "Upload successful! Go to your profile to load it into the pedigree build environment.";
                } else {
                    message = "Unable to upload your file. Did you use some other extension as .txt?";
                }
            }
        }

        WebContext ctx = new WebContext(
                request,
                response,
                request.getServletContext(),
                request.getLocale());
        ctx.setVariable("message", message);
        templateEngine.process("fileupload", ctx, response.getWriter());
    }
}
