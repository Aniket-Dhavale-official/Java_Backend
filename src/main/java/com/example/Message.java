package com.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class Message extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        int n1 = Integer.parseInt(req.getParameter("num1"));
        int n2 = Integer.parseInt(req.getParameter("num2"));
        int sum = n1 + n2;
        PrintWriter out = res.getWriter();
        out.println("<h2>" + n1 + " + " + n2 + " = " + sum + "</h2>");
    }
}
