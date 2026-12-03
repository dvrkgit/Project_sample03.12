
package com.devops.lab;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.Before;
import org.junit.Test;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class CalculatorServletTest {

    private CalculatorServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private StringWriter output;

    @Before
    public void setUp() throws Exception {
        servlet = new CalculatorServlet();

        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);

        output = new StringWriter();
        PrintWriter writer = new PrintWriter(output);

        when(response.getWriter()).thenReturn(writer);
    }

    @Test
    public void testAddition() throws Exception {
        when(request.getParameter("a")).thenReturn("10");
        when(request.getParameter("b")).thenReturn("20");
        when(request.getParameter("operation")).thenReturn("add");

        servlet.doGet(request, response);

        assertTrue(output.toString().contains("Result: 30"));
    }

    @Test
    public void testSubtraction() throws Exception {
        when(request.getParameter("a")).thenReturn("30");
        when(request.getParameter("b")).thenReturn("10");
        when(request.getParameter("operation")).thenReturn("subtract");

        servlet.doGet(request, response);

        assertTrue(output.toString().contains("Result: 20"));
    }

    @Test
    public void testMultiplication() throws Exception {
        when(request.getParameter("a")).thenReturn("5");
        when(request.getParameter("b")).thenReturn("4");
        when(request.getParameter("operation")).thenReturn("multiply");

        servlet.doGet(request, response);

        assertTrue(output.toString().contains("Result: 20"));
    }

    @Test
    public void testMissingFirstParameter() throws Exception {
        when(request.getParameter("a")).thenReturn(null);
        when(request.getParameter("b")).thenReturn("10");
        when(request.getParameter("operation")).thenReturn("add");

        servlet.doGet(request, response);

        assertTrue(output.toString().contains(
                "Use the calculator form on the home page."));
    }

    @Test
    public void testMissingSecondParameter() throws Exception {
        when(request.getParameter("a")).thenReturn("10");
        when(request.getParameter("b")).thenReturn(null);
        when(request.getParameter("operation")).thenReturn("add");

        servlet.doGet(request, response);

        assertTrue(output.toString().contains(
                "Use the calculator form on the home page."));
    }

    @Test
    public void testMissingOperation() throws Exception {
        when(request.getParameter("a")).thenReturn("10");
        when(request.getParameter("b")).thenReturn("20");
        when(request.getParameter("operation")).thenReturn(null);

        servlet.doGet(request, response);

        assertTrue(output.toString().contains(
                "Use the calculator form on the home page."));
    }

    @Test
    public void testUnsupportedOperation() throws Exception {
        when(request.getParameter("a")).thenReturn("10");
        when(request.getParameter("b")).thenReturn("20");
        when(request.getParameter("operation")).thenReturn("divide");

        servlet.doGet(request, response);

        verify(response).setStatus(
                HttpServletResponse.SC_BAD_REQUEST);
    }

    @Test
    public void testInvalidNumberInput() throws Exception {
        when(request.getParameter("a")).thenReturn("abc");
        when(request.getParameter("b")).thenReturn("20");
        when(request.getParameter("operation")).thenReturn("add");

        servlet.doGet(request, response);

        verify(response).setStatus(
                HttpServletResponse.SC_BAD_REQUEST);
    }
}
