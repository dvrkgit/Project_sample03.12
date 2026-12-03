package com.devops.lab;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/** Small servlet front end so the Maven WAR can be demonstrated on Tomcat 10. */
@WebServlet("/calculate")
public class CalculatorServlet extends HttpServlet {
    private final Calculator calculator = new Calculator();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String aText = request.getParameter("a");
        String bText = request.getParameter("b");
        String operation = request.getParameter("operation");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!doctype html><html><head><title>Calculation result</title></head><body>");
            if (aText == null || bText == null || operation == null) {
                out.println("<h2>Use the calculator form on the home page.</h2>");
            } else {
                int a = Integer.parseInt(aText);
                int b = Integer.parseInt(bText);
                int result;
                switch (operation) {
                    case "add" -> result = calculator.add(a, b);
                    case "subtract" -> result = calculator.subtract(a, b);
                    case "multiply" -> result = calculator.multiply(a, b);
                    default -> throw new IllegalArgumentException("Unsupported operation");
                }
                out.printf("<h1>Result: %d</h1>%n", result);
            }
            out.println("<p><a href='index.jsp'>Back</a></p></body></html>");
        } catch (IllegalArgumentException exception) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid input: " + exception.getMessage());
        }
    }
}
