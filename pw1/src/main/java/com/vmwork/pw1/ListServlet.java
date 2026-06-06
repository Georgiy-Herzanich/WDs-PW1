package com.vmwork.pw1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "listServlet", value = "/list-Servlet")
public class ListServlet extends HttpServlet {

  public void init() {
  }

  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=UTF-8");

    List<Product> products = new ArrayList<>();
    products.add(new Product(1, "яблуко", 7f));
    products.add(new Product(2, "груша ", 9f));
    products.add(new Product(3, "ківі", 9f));
    products.add(new Product(4, "апельсин", 10f));
    products.add(new Product(5, "банан", 10f));
    products.add(new Product(6, "маракуя", 30f));
    products.add(new Product(7, "10г болі", 0f));
    products.add(new Product(8, "3ч.л страданія", 0f));
    products.add(new Product(9, "3т багів", 0f));
    products.add(new Product(10, "мандаринка", 7f));

    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html>");
    out.println("<html lang=\"uk\">");
    out.println("<head>");
    out.println("<meta charset=\"UTF-8\">");
    out.println("<title>Список продуктів</title>");
    out.println("<style>");
    out.println("table { border-collapse: collapse; width: 100%; max-width: 600px; margin-top: 20px; }");
    out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
    out.println("th { background-color: #f2f2f2; }");
    out.println("nav { margin-bottom: 20px; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<nav>");
    out.println("<a href=\".\">Повернутися на головну</a>");
    out.println("</nav>");
    out.println("<h1>Список продуктів</h1>");
    out.println("<table>");
    out.println("<thead><tr><th>ID</th><th>Назва</th><th>Ціна (грн)</th></tr></thead>");
    out.println("<tbody>");
    products.forEach(product -> {
      out.println("<tr>");
      out.println("<td>" + product.getId() + "</td>");
      out.println("<td>" + product.getTitle() + "</td>");
      out.println("<td>" + product.getCost() + "</td>");
      out.println("</tr>");
    });
    out.println("</tbody>");
    out.println("</table>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
