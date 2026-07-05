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
    private final List<Product> products = List.of(
        new Product(1, "яблуко", 7.0), new Product(2, "груша", 9.0),
        new Product(3, "ківі", 9.0), new Product(4, "апельсин", 10.0),
        new Product(5, "банан", 10.0), new Product(6, "маракуя", 30.0),
        new Product(7, "10г болі", 0.0), new Product(8, "3ч.л страданія", 0.0),
        new Product(9, "3т багів", 0.0), new Product(10, "мандаринка", 7.0)
    );

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang=\"uk\"><head><meta charset=\"UTF-8\">");
        out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("<title>Список продуктів</title><style>");
        out.println("table{width:100%;border-collapse:collapse;margin-bottom:1rem;}");
        out.println("th,td{padding:8px;border:1px solid #ddd;text-align:left;}");
        out.println("tr:nth-child(even){background:#f9f9f9;}th{background:#eee;}</style></head><body>");
        out.println("<table><caption><h3>Наявні товари</h3></caption>");
        out.println("<thead><tr><th scope=\"col\">ID</th><th scope=\"col\">Назва</th><th scope=\"col\">Ціна (грн)</th></tr></thead><tbody>");
        for (Product p : products) {
            out.printf("<tr><td>%d</td><td>%s</td><td>%.2f</td></tr>%n", p.getId(), p.getTitle(), p.getCost());
        }
        out.println("</tbody></table><nav><a href=\"index.jsp\">Повернутися на головну</a></nav></body></html>");
    }
}
