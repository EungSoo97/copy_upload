package com.es.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show-all")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 전체 조회 하는법
        UserDAO.showAllPeople(request);
        // 어디로?
        request.getRequestDispatcher("output.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 등록하는 일
        UserDAO.addPeople(request);

        UserDAO.showAllPeople(request);
        // 어디로?
        request.getRequestDispatcher("output.jsp").forward(request, response);

        // 어디로?

    }

    public void destroy() {
    }
}