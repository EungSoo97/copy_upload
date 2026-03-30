package com.es.web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ResM {
    public static void showAllRes(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from restaurant_test";

        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            ResVO resVO = null;
            ArrayList<ResVO> restaurants = new ArrayList<>();
            while(rs.next()){
                resVO = new ResVO();
                resVO.setNo(rs.getInt("r_no"));
                resVO.setName(rs.getString("r_name"));
                resVO.setPlace(rs.getString("r_place"));
                resVO.setImg(rs.getString("r_img"));

                restaurants.add(resVO);
            }
            request.setAttribute("restaurants", restaurants);

        }catch(Exception e){

        }finally {
            DBManager.close(con,ps,rs);
        }


    }

    public static void addRes(HttpServletRequest request) {
        String savePath = request.getSession().getServletContext().getRealPath("upload");

        Connection con = null;
        PreparedStatement ps = null;

        String sql = "insert into restaurant_test values (restaurant_test_seq.nextval, ?, ?, ?)";
        System.out.println(savePath);
        try {
            MultipartRequest mr = new MultipartRequest(request, savePath,
                    1024*1024*20, "utf-8", new DefaultFileRenamePolicy());

            String name = mr.getParameter("n");
            String place = mr.getParameter("p");
            String img = mr.getFilesystemName("img");

            con = DBManager.connect();
            ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, place);
            ps.setString(3, img);

            if(ps.executeUpdate()== 1){
                System.out.println("add restaurant success");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }

    }

    public static void delRes(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "delete restaurant_test where r_no = ?";
        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("no"));

            if(ps.executeUpdate()== 1){
                System.out.println("delete restaurant success");
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }

    }

    public static void upResName(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "update restaurant_test set r_name = ? where r_no = ?";
        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(2, request.getParameter("pk"));
            ps.setString(1, request.getParameter("n"));
            if(ps.executeUpdate()== 1){
                System.out.println("update restaurant success");
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }
    }
}
