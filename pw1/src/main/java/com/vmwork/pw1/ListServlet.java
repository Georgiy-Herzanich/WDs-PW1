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
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\"><title>Товари</title>");
    out.println("<style>table{width:50%;border-collapse:collapse;margin-top:20px;}th,td{border:1px solid #ddd;padding:8px;}th{background:#f2f2f2;}tr:nth-child(even){background:#fafafa;}</style></head><body>");
    out.println("<h1>Наші товари</h1><table><caption>Перелік доступних товарів та їх ціни</caption>");
    out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead><tbody>");
    for (Product p : products) {
      out.println(String.format("<tr><td>%d</td><td>%s</td><td>%.2f</td></tr>", p.getId(), p.getTitle(), p.getCost()));
    }
    out.println("</tbody></table><p><a href=\"./\">Повернутися на головну</a></p></body></html>");
  }
}
