package com.vmwork.pw1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "simpleHttpServlet", value = "/simple-Http-Servlet")
public class SimpleHttpServlet extends HttpServlet {
  public int counter = 0;

  public void init() {
  }

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html");

    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html>");
    out.println("<html lang=\"uk\">");
    out.println("<head>");
    out.println("    <meta charset=\"UTF-8\">");
    out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
    out.println("    <title>Деталі запиту</title>");
    out.println("</head>");
    out.println("<body>");
    out.println("    <nav aria-label=\"Навігація\">");
    out.println("        <a href=\".\" aria-label=\"Повернутися на головну сторінку\">На головну</a>");
    out.println("    </nav>");
    out.println("    <h1>Деталі HTTP запиту</h1>");
    out.println("    <ul>");
    out.println("        <li>Метод getContextPath(): " + request.getContextPath() + "</li>");
    out.println("        <li>Метод getServletPath(): " + request.getServletPath() + "</li>");
    out.println("        <li>Метод getPathInfo(): " + request.getPathInfo() + "</li>");
    out.println("        <li>Метод getQueryString(): " + request.getQueryString() + "</li>");
    out.println("        <li>Метод getParameter(param1): " + request.getParameter("param1") + "</li>");
    out.println("        <li>Метод getParameter(param2): " + request.getParameter("param2") + "</li>");
    out.println("        <li>Метод getHeader(User-Agent): " + request.getHeader("User-Agent") + "</li>");
    out.println("        <li>Метод getSession(true): " + request.getSession(true) + "</li>");
    out.println("        <li>Лічильник відвідувань: " + (++counter) + "</li>");
    out.println("    </ul>");
    out.println("</body></html>");
  }

  public void destroy() {
  }
}
