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
    out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
    out.println("<title>Список товарів</title>");
    out.println("<style>");
    out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; font-family: sans-serif; }");
    out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
    out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
    out.println("th { background-color: #4CAF50; color: white; }");
    out.println("nav { margin-top: 20px; }");
    out.println("</style>");
    out.println("</head>");
    out.println("<body>");
    out.println("<table>");
    out.println("<caption>Список доступних товарів</caption>");
    out.println("<thead><tr><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead>");
    out.println("<tbody>");
    for (Product product : products) {
      out.println("<tr><td>" + product.getTitle() + "</td><td>" + String.format("%.2f", product.getCost()) + "</td></tr>");
    }
    out.println("</tbody></table>");
    out.println("<nav><a href=\"./\">Повернутися на головну</a></nav>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
