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
    out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">" +
        "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
        "<title>Список товарів</title><style>table{width:100%;border-collapse:collapse;margin-top:20px;}" +
        "th,td{padding:12px;text-align:left;border-bottom:1px solid #ddd;}caption{font-size:1.5em;margin-bottom:10px;}" +
        "tr:nth-child(even){background-color:#f9f9f9;}th{background-color:#4CAF50;color:white;}</style></head><body>" +
        "<table><caption>Список доступних товарів</caption><thead><tr><th scope=\"col\">ID</th>" +
        "<th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead><tbody>");
    products.forEach(p -> out.printf("<tr><td>%d</td><td>%s</td><td>%.2f</td></tr>%n", p.getId(), p.getTitle(), p.getCost()));
    out.println("</tbody></table><br/><nav><a href=\"./\">Повернутися на головну</a></nav></body></html>");
  }
}
