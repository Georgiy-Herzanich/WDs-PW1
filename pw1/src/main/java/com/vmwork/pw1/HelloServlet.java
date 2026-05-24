package com.vmwork.pw1;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"uk\">");
        out.println("<head>");
        out.println("    <meta charset=\"UTF-8\">");
        out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("    <title>Hello Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <nav aria-label=\"Навігація\">");
        out.println("        <a href=\".\" aria-label=\"Повернутися на головну сторінку\">На головну</a>");
        out.println("    </nav>");
        out.println("    <h1>" + message + "</h1>");
        out.println("</body></html>");
    }

    public void destroy() {
    }
}