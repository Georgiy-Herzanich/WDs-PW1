package com.vmwork.pw1;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Привіт!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"uk\">");
        out.println("<head>");
        out.println("  <meta charset=\"UTF-8\">");
        out.println("  <title>Hello Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("  <h1>" + message + "</h1>");
        out.println("  <br/>");
        out.println("  <nav>");
        out.println("    <a href=\"" + request.getContextPath() + "/\">Повернутися на головну</a>");
        out.println("  </nav>");
        out.println("</body>");
        out.println("</html>");
    }

    public void destroy() {
    }
}
