package com.ohgiraffers.practice827;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/1_test")
public class TestServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String a = req.getParameter("1");
        String b = req.getParameter("2");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        RequestDispatcher rd = req.getRequestDispatcher("/1_test.jsp");
        rd.forward(req,resp);
    }
}
