package com.es.board.account;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "account", value = "/user-login")
public class AccountC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        if (request.getParameter("type") != null && request.getParameter("type").equals("m")) {
            if (AccountM.AM.loginCheck(request)) {
                // id로 조회하는일 x - 이미 세션에 저장 되어 있음.
                request.setAttribute("content", "jsp/account/myPage.jsp");
            } else {
                request.setAttribute("content", "home.jsp");
            }
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else if (request.getParameter("type") != null && request.getParameter("type").equals("d")){
            AccountM.AM.deleteUser(request);


            response.sendRedirect("hello-servlet");

        }else if (request.getParameter("type") != null && request.getParameter("type").equals("e")){


            if (AccountM.AM.loginCheck(request)) {
                // id로 조회하는일 x - 이미 세션에 저장 되어 있음.
                request.setAttribute("content", "jsp/account/editPage.jsp");
            } else {
                request.setAttribute("content", "home.jsp");
            }

            request.getRequestDispatcher("index.jsp").forward(request, response);


        }else{

            AccountM.AM.logOut(request);
            response.sendRedirect("hello-servlet");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (request.getParameter("type") != null && request.getParameter("type").equals("D")) {
            if(AccountM.AM.deleteUser(request)) {
                response.sendRedirect("hello-servlet");
            }else {
                response.sendRedirect("user-login?type=m");
            }
        }else if (request.getParameter("type") != null && request.getParameter("type").equals("E")) {
            if (AccountM.AM.loginCheck(request)) {
                AccountM.AM.editUser(request);

            }
            response.sendRedirect("user-login?type=m");


        }else{
            AccountM.AM.login(request);

            AccountM.AM.loginCheck(request);
            request.setAttribute("content", "home.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }

    }

    public void destroy() {
    }
}