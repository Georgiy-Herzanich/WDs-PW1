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
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
    out.println("<title>Список товарів</title><style>");
    out.println("table{width:100%;border-collapse:collapse;margin-bottom:1rem;}");
    out.println("th,td{padding:8px;text-align:left;border-bottom:1px solid #ddd;}");
    out.println("tr:nth-child(even){background-color:#f2f2f2;} th{background-color:#4CAF50;color:white;}");
    out.println("</style></head><body><h1>Магазин</h1><table><caption>Список наших товарів</caption>");
    out.println("<thead><tr><th scope=\"col\">Назва</th><th scope=\"col\">Ціна</th></tr></thead><tbody>");
    for (Product p : products) {
      out.printf("<tr><td>%s</td><td>%.2f грн</td></tr>%n", p.getTitle(), p.getCost());
    }
    out.println("</tbody></table><nav><a href=\"./\">Повернутися на головну</a></nav></body></html>");
  }
}
