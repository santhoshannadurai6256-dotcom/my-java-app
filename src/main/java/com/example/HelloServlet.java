package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Servlet 3.0+ annotation for mapping the servlet to the URL /hello
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    
    // Serial Version UID is a good practice for Servlets
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Hello World Servlet</title></head>");
        out.println("<body>");
        out.println("<h1>Hello from the Java Servlet!</h1>");
        out.println("<p>This confirms the successful deployment of the WAR file.</p>");
        out.println("<a href=\"./\">Go back to Index</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
