package com.es.board.review;

import com.es.board.account.AccountM;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "review", value = "/review")
public class ReviewC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        AccountM.AM.loginCheck(request);
        if (request.getParameter("type") != null && request.getParameter("type").equals("a")){
            request.setAttribute("content", "jsp/review/review_add.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }else if (request.getParameter("type") != null && request.getParameter("type").equals("d")){
            ReviewM.RM.getReview(request);

            request.setAttribute("content", "jsp/review/review_detail.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        }else if (request.getParameter("type") != null && request.getParameter("type").equals("u")) {
            ReviewM.RM.getReview(request);

            request.setAttribute("content", "jsp/review/review_update.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }else if (request.getParameter("type") != null && request.getParameter("type").equals("D")){
            ReviewM.RM.deleteReview(request);

            response.sendRedirect("review");
        }else {
            String p = request.getParameter("p");
            int page = 1;
            if (p != null){
                page = Integer.parseInt(p);
            }

            ReviewM.RM.showAllReview(request);

            ReviewM.RM.paging(page, request);
            request.setAttribute("content", "jsp/review/review.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        AccountM.AM.loginCheck(request);
        if(request.getParameter("type") != null && request.getParameter("type").equals("A")){
            ReviewM.RM.addReview(request);
            response.sendRedirect("review");

        }else if (request.getParameter("type") != null && request.getParameter("type").equals("U")){
            ReviewM.RM.updateReview(request);

            response.sendRedirect("review?type=d&pk="+request.getParameter("no"));


        }
    }

    public void destroy() {
    }
}