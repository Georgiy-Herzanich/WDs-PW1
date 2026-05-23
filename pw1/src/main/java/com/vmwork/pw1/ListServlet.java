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
    response.setContentType("text/html");

    List<Product> products = ProductRepository.getAll();

    PrintWriter out = response.getWriter();
    out.println("<html><body>");
    out.println("<ul>");
    products.forEach(product -> {
      out.println("<li>" + product.getTitle() + " Ціна: " + product.getPrice() + " грн" + "</li>");
    });
    out.println("</ul>");
    out.println("</body></html>");
  }

}
