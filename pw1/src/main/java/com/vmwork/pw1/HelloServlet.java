package com.vmwork.pw1;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"uk\">");
        out.println("<head><meta charset=\"UTF-8\"><title>Привіт</title></head>");
        out.println("<body>");
        out.println("<h1>Привіт!</h1>");
        out.println("<p><a href=\"./\">Повернутися на головну</a></p>");
        out.println("</body></html>");
    }
}
