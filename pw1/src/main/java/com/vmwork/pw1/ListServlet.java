package com.vmwork.pw1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "listServlet", value = "/list-Servlet")
public class ListServlet extends HttpServlet {
  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=UTF-8");
    List<Product> products = List.of(
      new Product(1, "яблуко", 7.0), new Product(2, "груша", 9.0),
      new Product(3, "ківі", 9.0), new Product(4, "апельсин", 10.0),
      new Product(5, "банан", 10.0), new Product(6, "маракуя", 30.0),
      new Product(7, "10г болі", 0.0), new Product(8, "3ч.л страданія", 0.0),
      new Product(9, "3т багів", 0.0), new Product(10, "мандаринка", 7.0)
    );
    PrintWriter out = response.getWriter();
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><title>Продукти</title>");
    out.println("<style>table{border-collapse:collapse;width:100%;margin-bottom:1rem}th,td{border:1px solid #ddd;padding:8.0px}tr:nth-child(even){background-color:#f9f9f9}th{background:#04AA6D;color:#fff;text-align:left}</style></head><body>");
    out.println("<table><caption>Список продуктів</caption><thead><tr><th scope=\"col\">Назва</th><th scope=\"col\">Ціна</th></tr></thead><tbody>");
    for (Product p : products) out.printf("<tr><td>%s</td><td>%.2f грн</td></tr>%n", p.getTitle(), p.getCost());
    out.println("</tbody></table><a href=\"./\">Повернутися на головну</a></body></html>");
  }
}
