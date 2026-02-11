package com.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

//another servlet created to show RequestDispatcher
public class Add extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
        PrintWriter out = res.getWriter();
        int a = (int) req.getAttribute("passer");// converting object to integer, get Attribute used to take value from
                                                 // servlet Message
        out.println("Second servlet called");
        out.println("Answer is = " + a);
    }
}
