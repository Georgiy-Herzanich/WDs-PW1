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

  private String esc(String t) {
    return t == null ? "<i>null</i>" : t.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
  }

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=UTF-8");
    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
    out.println("<title>Інформація про запит</title><style>");
    out.println("body { font-family: sans-serif; margin: 20px; line-height: 1.5; }");
    out.println("table { border-collapse: collapse; width: 100%; max-width: 800px; }");
    out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
    out.println("th { background: #f4f4f4; } tr:nth-child(even) { background: #fafafa; }");
    out.println("</style></head><body><h1>Деталі HTTP запиту</h1><table>");
    out.println("<thead><tr><th scope=\"col\">Метод</th><th scope=\"col\">Значення</th></tr></thead><tbody>");
    out.println("<tr><td>getContextPath()</td><td>" + (request.getContextPath().isEmpty() ? "<i>порожньо</i>" : esc(request.getContextPath())) + "</td></tr>");
    out.println("<tr><td>getServletPath()</td><td>" + esc(request.getServletPath()) + "</td></tr>");
    out.println("<tr><td>getQueryString()</td><td>" + esc(request.getQueryString()) + "</td></tr>");
    out.println("<tr><td>getParameter(param1)</td><td>" + esc(request.getParameter("param1")) + "</td></tr>");
    out.println("<tr><td>getHeader(User-Agent)</td><td>" + esc(request.getHeader("User-Agent")) + "</td></tr>");
    out.println("<tr><td>getSession(true)</td><td><code>" + esc(request.getSession(true).getId()) + "</code></td></tr>");
    out.println("</tbody></table><p><b>Кількість запитів: " + (++counter) + "</b></p>");
    out.println("<footer><nav><a href=\"./\">Повернутися на головну</a></nav></footer></body></html>");
  }
}
