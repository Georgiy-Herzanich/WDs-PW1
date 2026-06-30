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
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
    out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
    out.println("<style>table{border-collapse:collapse;width:100%;max-width:600px;margin:20px 0}caption{font-weight:bold;font-size:1.2em;margin-bottom:10px;text-align:left}th,td{border:1px solid #ddd;padding:12px;text-align:left}thead th{background-color:#f4f4f4}tbody tr:nth-child(even){background-color:#f9f9f9}tbody tr:hover{background-color:#f1f1f1}.nav-link{display:inline-block;margin-top:20px;text-decoration:none;color:#0066cc}.nav-link:hover{text-decoration:underline}</style>");
    out.println("<title>Список товарів</title></head><body>");
    out.println("<table><caption>Список доступних товарів</caption>");
    out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна</th></tr></thead><tbody>");
    products.forEach(product -> {
      out.println(String.format("<tr><td>%d</td><td>%s</td><td>%.2f грн</td></tr>",
          product.getId(), product.getTitle().trim(), product.getCost()));
    });
    out.println("</tbody></table>");
    out.println("<a href=\"/\" class=\"nav-link\">Повернутися на головну</a>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
