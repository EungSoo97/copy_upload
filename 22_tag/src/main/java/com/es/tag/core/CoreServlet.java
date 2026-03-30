package com.es.tag.core;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/core")
public class CoreServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setAttribute("content", "core/core_in.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("content", "core/core_output.jsp");
        CoreModel.work(request);
        request.getRequestDispatcher("main.jsp").forward(request, response);



    }

    public void destroy() {
    }
}