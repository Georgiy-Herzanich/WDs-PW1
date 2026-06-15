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
    out.println("body { font-family: sans-serif; line-height: 1.6; margin: 20px; }");
    out.println("table { border-collapse: collapse; width: 100%; max-width: 600px; }");
    out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
    out.println("th { background-color: #f4f4f4; }");
    out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
    out.println("nav { margin-top: 20px; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<h1>Список продуктів</h1>");
    out.println("<table>");
    out.println("<caption>Перелік доступних товарів та їх ціни</caption>");
    out.println("<thead>");
    out.println("<tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr>");
    out.println("</thead>");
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
    out.println("<nav>");
    out.println("<a href=\"index.jsp\">Повернутися на головну</a>");
    out.println("</nav>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
