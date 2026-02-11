package com.example;

//packages required for servlet
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.io.PrintWriter;

//inheriting HttpServlet class
public class Message extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, jakarta.servlet.ServletException
    // handling the exceptions thrown, IO and servlet exceptions
    {
        int n1 = Integer.parseInt(req.getParameter("num1"));
        int n2 = Integer.parseInt(req.getParameter("num2"));
        int sum = n1 + n2;
        PrintWriter out = res.getWriter();// printing on screen - object created
        out.println("<h2>" + n1 + " + " + n2 + " = " + sum + "</h2>");
        RequestDispatcher rd = req.getRequestDispatcher("add"); // Request Dispatcher object used (When we dont want
                                                                // third party routing)
        // always call all the servlet operations before forwrding the request to
        // another servlet
        req.setAttribute("passer", sum);// passing variable sum to other servlet(Add)
        rd.forward(req, res);// forwarding the request to another servlet(Add)
    }
}
