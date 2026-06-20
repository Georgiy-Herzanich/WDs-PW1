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
    products.add(new Product(1, "яблуко", 7.0));
    products.add(new Product(2, "груша", 9.0));
    products.add(new Product(3, "ківі", 9.0));
    products.add(new Product(4, "апельсин", 10.0));
    products.add(new Product(5, "банан", 10.0));
    products.add(new Product(6, "маракуя", 30.0));
    products.add(new Product(7, "10г болі", 0.0));
    products.add(new Product(8, "3ч.л страданія", 0.0));
    products.add(new Product(9, "3т багів", 0.0));
    products.add(new Product(10, "мандаринка", 7.0));

    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html>");
    out.println("<html lang=\"uk\">");
    out.println("<head>");
    out.println("<meta charset=\"UTF-8\">");
    out.println("<title>Список продуктів</title>");
    out.println("<style>");
    out.println("body { font-family: sans-serif; margin: 20px; }");
    out.println("table { border-collapse: collapse; width: 100%; max-width: 600px; margin-bottom: 20px; }");
    out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
    out.println("th { background-color: #f4f4f4; }");
    out.println("tr:nth-child(even) { background-color: #fafafa; }");
    out.println("caption { font-weight: bold; font-size: 1.2em; margin-bottom: 10px; text-align: left; }");
    out.println(".back-link { display: inline-block; margin-top: 10px; color: #0066cc; text-decoration: none; }");
    out.println(".back-link:hover { text-decoration: underline; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<table>");
    out.println("<caption>Наші продукти</caption>");
    out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead>");
    out.println("<tbody>");
    for (Product product : products) {
      out.println("<tr>");
      out.println("<th scope=\"row\">" + product.getId() + "</th>");
      out.println("<td>" + product.getTitle().trim() + "</td>");
      out.println("<td>" + String.format("%.2f", product.getCost()) + "</td>");
      out.println("</tr>");
    }
    out.println("</tbody>");
    out.println("</table>");
    out.println("<a href=\"/\" class=\"back-link\">← Повернутися на головну</a>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
