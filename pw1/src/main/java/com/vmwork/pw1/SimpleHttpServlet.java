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

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=UTF-8");
    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
    out.println("<title>Деталі запиту</title><style>");
    out.println("body{font-family:sans-serif;line-height:1.6;margin:20px}");
    out.println("table{border-collapse:collapse;width:100%;max-width:800px;margin-bottom:20px}");
    out.println("th,td{text-align:left;padding:12px;border:1px solid #ddd}");
    out.println("tr:nth-child(even){background-color:#f2f2f2}caption{font-size:1.5em;margin-bottom:10px;font-weight:bold;text-align:left}");
    out.println("a{color:#0066cc;text-decoration:none}a:hover,a:focus{text-decoration:underline;outline:2px solid #0066cc;outline-offset:2px}");
    out.println(".counter{font-weight:bold;font-size:1.2em;color:#d9534f}</style></head><body>");
    out.println("<table><caption>Інформація про HTTP-запит</caption>");
    out.println("<thead><tr><th scope=\"col\">Метод/Параметр</th><th scope=\"col\">Значення</th></tr></thead><tbody>");
    String[][] data = {{"getContextPath()", request.getContextPath()}, {"getServletPath()", request.getServletPath()},
        {"getPathInfo()", request.getPathInfo()}, {"getQueryString()", request.getQueryString()},
        {"getParameter(param1)", request.getParameter("param1")}, {"getParameter(param2)", request.getParameter("param2")},
        {"getHeader(User-Agent)", request.getHeader("User-Agent")}, {"getSession(true)", String.valueOf(request.getSession(true))}};
    for (String[] row : data) {
      out.println("<tr><td>" + row[0] + "</td><td>" + esc(row[1]) + "</td></tr>");
    }
    out.println("</tbody></table><p>Кількість запитів: <span class=\"counter\">" + (++counter) + "</span></p>");
    out.println("<nav><a href=\"index.jsp\">Повернутися на головну</a></nav></body></html>");
  }

  private String esc(String s) {
    if (s == null) return "null";
    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
  }
}
