package com.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.io.PrintWriter;

public class Message extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, jakarta.servlet.ServletException {
        int n1 = Integer.parseInt(req.getParameter("num1"));
        int n2 = Integer.parseInt(req.getParameter("num2"));
        int sum = n1 + n2;
        PrintWriter out = res.getWriter();
        out.println("<h2>" + n1 + " + " + n2 + " = " + sum + "</h2>");
        RequestDispatcher rd = req.getRequestDispatcher("add");
        rd.forward(req, res);
    }
}
