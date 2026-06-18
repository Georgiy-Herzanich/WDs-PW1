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
    response.setContentType("text/html;charset=UTF-8");

    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html>");
    out.println("<html lang=\"uk\">");
    out.println("<head>");
    out.println("<meta charset=\"UTF-8\">");
    out.println("<title>Запит інформації</title>");
    out.println("<style>");
    out.println("body { font-family: sans-serif; margin: 20px; }");
    out.println("table { border-collapse: collapse; width: 100%; max-width: 800px; margin-top: 20px; }");
    out.println("th, td { text-align: left; padding: 8px; border-bottom: 1px solid #ddd; }");
    out.println("th { background-color: #f4f4f4; width: 30%; }");
    out.println(".nav { margin-bottom: 20px; }");
    out.println(".counter { margin-top: 20px; font-weight: bold; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<nav class=\"nav\"><a href=\"index.jsp\">← Повернутися на головну</a></nav>");
    out.println("<h1>Інформація про запит</h1>");
    out.println("<table>");
    out.println("<caption>Технічні деталі поточного HTTP-запиту</caption>");
    out.println("<tr><th scope=\"row\">Метод getContextPath()</th><td>" + escapeHtml(request.getContextPath()) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getServletPath()</th><td>" + escapeHtml(request.getServletPath()) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getPathInfo()</th><td>" + escapeHtml(request.getPathInfo()) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getQueryString()</th><td>" + escapeHtml(request.getQueryString()) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getParameter(param1)</th><td>" + escapeHtml(request.getParameter("param1")) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getParameter(param2)</th><td>" + escapeHtml(request.getParameter("param2")) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getHeader(User-Agent)</th><td>" + escapeHtml(request.getHeader("User-Agent")) + "</td></tr>");
    out.println("<tr><th scope=\"row\">Метод getSession(true)</th><td>" + escapeHtml(String.valueOf(request.getSession(true))) + "</td></tr>");
    out.println("</table>");
    out.println("<div class=\"counter\">Кількість запитів: " + (++counter) + "</div>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

  private String escapeHtml(String input) {
    if (input == null) return "null";
    return input.replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
        .replace("'", "&#39;");
  }
}
