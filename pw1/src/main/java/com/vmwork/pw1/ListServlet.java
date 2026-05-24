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
    response.setContentType("text/html");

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
    out.println("<!DOCTYPE html>");
    out.println("<html lang=\"uk\">");
    out.println("<head>");
    out.println("    <meta charset=\"UTF-8\">");
    out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
    out.println("    <title>Список товарів</title>");
    out.println("    <style>");
    out.println("        table { width: 50%; border-collapse: collapse; margin-top: 20px; }");
    out.println("        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
    out.println("        th { background-color: #f2f2f2; }");
    out.println("        nav { margin-bottom: 20px; }");
    out.println("    </style>");
    out.println("</head>");
    out.println("<body>");
    out.println("    <nav aria-label=\"Навігація\">");
    out.println("        <a href=\".\" aria-label=\"Повернутися на головну сторінку\">На головну</a>");
    out.println("    </nav>");
    out.println("    <h1>Список товарів</h1>");
    out.println("    <table>");
    out.println("        <thead>");
    out.println("            <tr>");
    out.println("                <th>ID</th>");
    out.println("                <th>Назва</th>");
    out.println("                <th>Ціна (грн)</th>");
    out.println("            </tr>");
    out.println("        </thead>");
    out.println("        <tbody>");
    products.forEach(product -> {
      out.println("            <tr>");
      out.println("                <td>" + product.getId() + "</td>");
      out.println("                <td>" + product.getTitle() + "</td>");
      out.println("                <td>" + product.getCost() + "</td>");
      out.println("            </tr>");
    });
    out.println("        </tbody>");
    out.println("    </table>");
    out.println("</body></html>");
  }

  public void destroy() {
  }

}
