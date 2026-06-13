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
    out.println("  <meta charset=\"UTF-8\">");
    out.println("  <title>Список товарів</title>");
    out.println("  <style>");
    out.println("    body { font-family: -apple-system, BlinkMacSystemFont, \"Segoe UI\", Roboto, Helvetica, Arial, sans-serif; line-height: 1.5; margin: 2rem; color: #333; }");
    out.println("    table { border-collapse: collapse; width: 100%; max-width: 800px; margin-top: 1rem; border: 1px solid #dee2e6; }");
    out.println("    th, td { padding: 12px 15px; text-align: left; border-bottom: 1px solid #dee2e6; }");
    out.println("    th { background-color: #f8f9fa; font-weight: 600; text-transform: uppercase; font-size: 0.85rem; letter-spacing: 0.05em; color: #495057; }");
    out.println("    tr:nth-child(even) { background-color: #fcfcfc; }");
    out.println("    tr:hover { background-color: #f1f3f5; }");
    out.println("    caption { text-align: left; margin-bottom: 0.75rem; font-style: italic; color: #6c757d; font-size: 0.9rem; }");
    out.println("    .back-link { display: inline-flex; align-items: center; margin-bottom: 1.5rem; color: #0066cc; text-decoration: none; font-weight: 500; }");
    out.println("    .back-link:hover { text-decoration: underline; }");
    out.println("    h1 { margin-top: 0; margin-bottom: 1rem; font-size: 2rem; }");
    out.println("  </style>");
    out.println("</head>");
    out.println("<body>");
    out.println("  <nav aria-label=\"Навігація\">");
    out.println("    <a href=\".\" class=\"back-link\" aria-label=\"Повернутися на головну сторінку\">← Повернутися на головну</a>");
    out.println("  </nav>");
    out.println("  <main>");
    out.println("    <h1>Список товарів</h1>");
    out.println("    <table>");
    out.println("      <caption>Перелік доступних товарів та їх вартість у гривнях</caption>");
    out.println("      <thead>");
    out.println("        <tr>");
    out.println("          <th scope=\"col\">ID</th>");
    out.println("          <th scope=\"col\">Назва</th>");
    out.println("          <th scope=\"col\">Ціна (грн)</th>");
    out.println("        </tr>");
    out.println("      </thead>");
    out.println("      <tbody>");
    products.forEach(product -> {
      out.println("        <tr>");
      out.println("          <td>" + product.getId() + "</td>");
      out.println("          <td>" + product.getTitle() + "</td>");
      out.println("          <td>" + String.format("%.2f", product.getCost()) + "</td>");
      out.println("        </tr>");
    });
    out.println("      </tbody>");
    out.println("    </table>");
    out.println("  </main>");
    out.println("</body>");
    out.println("</html>");
  }

  public void destroy() {
  }

}
