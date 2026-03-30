package com.es.board.movie;

import com.es.board.account.AccountM;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "movie", value = "/movie")
public class MovieC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        AccountM.AM.loginCheck(request);
        if (request.getParameter("type") != null && request.getParameter("type").equals("d")) {
            MovieM.MOVIEM.delMovie(request);

            response.sendRedirect("movie");

        } else if (request.getParameter("type") != null && request.getParameter("type").equals("D")) {
            MovieM.MOVIEM.getMovie(request);

            request.setAttribute("content", "jsp/movie/movie_detail.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } else if (request.getParameter("type") != null && request.getParameter("type").equals("u")) {
            // 그 영화 하나 정보
            MovieM.MOVIEM.getMovie(request);

            request.setAttribute("content", "jsp/movie/movie_update.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } else if (request.getParameter("type") != null && request.getParameter("type").equals("e")){
            MovieM.MOVIEM.getMovie(request);

            request.setAttribute("content", "jsp/movie/movie_edit.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);


        }else{
            String p = request.getParameter("p");
            int page = 1;
            if (p != null){
                page = Integer.parseInt(p);
            }
            MovieM.MOVIEM.showAllMovie(request);

            MovieM.MOVIEM.paging(page, request);

            request.setAttribute("content", "jsp/movie/movie.jsp");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (request.getParameter("type") != null && request.getParameter("type").equals("U")) {
            MovieM.MOVIEM.upMovie(request);

//            MovieM.getMovie(request);
//            request.setAttribute("content", "jsp/movie/movie_detail.jsp");
//            request.getRequestDispatcher("index.jsp").forward(request, response);

            response.sendRedirect("movie?type=D&no=" + request.getParameter("no"));
        } else if (request.getParameter("type") != null && request.getParameter("type").equals("E")){
            MovieM.MOVIEM.upMovie2(request);

            response.sendRedirect("movie?type=D&no=" + request.getAttribute("noo"));

        }else{

            MovieM.MOVIEM.addMovie(request);

            response.sendRedirect("movie");
        }
    }

    public void destroy() {
    }
}