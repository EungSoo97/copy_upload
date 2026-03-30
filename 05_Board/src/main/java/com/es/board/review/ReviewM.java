package com.es.board.review;

import com.es.board.main.DBManager;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class ReviewM {

    public static final ReviewM RM = new ReviewM();

    public Connection con = null;

    private ReviewM() {
        try {
            con = DBManager.connect();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public ArrayList<ReviewDTO> showAllReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from review_test order by r_date";
        try{
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            ReviewDTO reviewDTO = null;
            ArrayList<ReviewDTO> reviews = new ArrayList<>();
            while(rs.next()){
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");

                reviewDTO = new ReviewDTO();

                reviewDTO.setNo(no);
                reviewDTO.setTitle(title);
                reviewDTO.setTxt(txt);
                reviewDTO.setDate(date);

                reviews.add(reviewDTO);
            }
            return reviews;
//                request.setAttribute("reviews",reviews);


        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBManager.close(con,ps,rs);
        }
        return null;

    }

    public void addReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;

        String Sql = "insert into review_test values(review_test_seq.nextval,?,?,sysdate)";

        String title = request.getParameter("title");
        String txt = request.getParameter("txt");


        try{
//            con = DBManager.connect();
            ps = con.prepareStatement(Sql);
            request.setCharacterEncoding("UTF-8");
            ps.setString(1, title);
            ps.setString(2, txt);

            if(ps.executeUpdate()==1){
                System.out.println("add review success");
                showAllReview(request);
            }


        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBManager.close(con,ps,null);
        }

    }

    public void getReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from review_test where r_no=?";
        try{
//            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("pk"));
            rs = ps.executeQuery();
            ReviewDTO reviewDTO = null;
            if(rs.next()){
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");

                reviewDTO = new ReviewDTO();
                reviewDTO.setNo(no);
                reviewDTO.setTitle(title);
                reviewDTO.setTxt(txt);
                reviewDTO.setDate(date);
            }
            request.setAttribute("review",reviewDTO);


        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBManager.close(con,ps,rs);
        }


    }

    public void updateReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;

        String Sql = "update review_test set r_title=?,r_txt=? where r_no=?";

        String title = request.getParameter("title");
        String txt = request.getParameter("txt");
        String no = request.getParameter("no");

        try{
//            con = DBManager.connect();
            ps = con.prepareStatement(Sql);
            request.setCharacterEncoding("UTF-8");
            ps.setString(1, title);
            ps.setString(2, txt);
            ps.setString(3, no);

            if(ps.executeUpdate()==1){
                System.out.println("update review success");
            }


        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBManager.close(con,ps,null);
        }


    }

    public void deleteReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement ps = null;

        String Sql = "delete review_test where r_no=?";

        String no = request.getParameter("pk");

        try{
//            con = DBManager.connect();
            ps = con.prepareStatement(Sql);
            ps.setString(1, no);

            if(ps.executeUpdate()==1){
                System.out.println("delete review success");
            }


        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBManager.close(con,ps,null);
        }

    }

    public void paging(int pageNum, HttpServletRequest request) {
        request.setAttribute("currentPage", pageNum);
        ArrayList<ReviewDTO> reviews = showAllReview(request);
        int total = reviews.size();
        int cnt = 3;

        int totalPage = (int) Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        int start = total - (cnt * (pageNum - 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<ReviewDTO> items = new ArrayList<>();

        for(int i = start-1; i > end; i--){
            items.add(reviews.get(i));
        }

        request.setAttribute("reviews", items);

    }
}
