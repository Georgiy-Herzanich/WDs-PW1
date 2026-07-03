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
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
    out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><title>Товари</title>");
    out.println("<style>table{border-collapse:collapse;width:100%;max-width:600px;margin-bottom:20px}");
    out.println("th,td{border:1px solid #ddd;padding:8px}tr:nth-child(even){background-color:#f2f2f2}");
    out.println("th{background-color:#4CAF50;color:white}caption{font-size:1.5em;font-weight:bold;margin:10px 0}</style></head><body>");
    out.println("<table><caption>Список доступних товарів</caption>");
    out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна</th></tr></thead><tbody>");
    for (Product p : products) {
      out.println("<tr><td>" + p.getId() + "</td><td>" + p.getTitle() + "</td><td>" + String.format("%.2f", p.getCost()) + " грн</td></tr>");
    }
    out.println("</tbody></table><nav><a href=\"./\">Повернутися на головну</a></nav></body></html>");
  }
}
