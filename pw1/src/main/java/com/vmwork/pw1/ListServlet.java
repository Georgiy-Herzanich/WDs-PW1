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
    out.println("<title>Список товарів</title>");
    out.println("<style>");
    out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; font-family: sans-serif; }");
    out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
    out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
    out.println("th { background-color: #f4f4f4; color: #333; font-weight: bold; }");
    out.println("caption { padding: 10px; font-weight: bold; text-align: left; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<h1>Продуктовий асортимент</h1>");
    out.println("<table>");
    out.println("<caption>Список доступних товарів та їх вартість</caption>");
    out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead>");
    out.println("<tbody>");
    products.forEach(product -> {
      out.println("<tr>");
      out.println("<td>" + product.getId() + "</td>");
      out.println("<td>" + product.getTitle() + "</td>");
      out.println("<td>" + String.format("%.2f", product.getCost()) + "</td>");
      out.println("</tr>");
    });
    out.println("</tbody>");
    out.println("</table>");
    out.println("<nav><a href=\"index.jsp\">Повернутися на головну</a></nav>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
