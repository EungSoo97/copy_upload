package com.es.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static void getAllMember(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            con = DBManager.connect();
            String sql = "select * from member_test";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            int no, age;
            String name;
            MemberDTO memberDTO = null;
            ArrayList<MemberDTO> members = new ArrayList<>();
            while(rs.next()){
                no = rs.getInt("m_no");
                name = rs.getString("m_name");
                age = rs.getInt(3);
                memberDTO = new MemberDTO(no, name, age);
                members.add(memberDTO);
            }
            System.out.println(members);
            request.setAttribute("members", members);
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con, ps, rs);
        }

    }
    public static void addMember(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "insert into member_test values (member_test_seq.nextval,?,?)";
        try {
            String name = request.getParameter("n");
            int age = Integer.parseInt(request.getParameter("a"));
            con = DBManager.connect();
            ps=con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);

            if (ps.executeUpdate() == 1) {
                System.out.println("insert success");
            }


        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con, ps, null);
        }


    }

    public static void delMember(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "delete member_test where m_no = ?";
        try {
            con = DBManager.connect();
            ps=con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(request.getParameter("num")));

            if (ps.executeUpdate() == 1) {
                System.out.println("delete success");
            }


        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con, ps, null);
        }

    }
    public static void upMember(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "update member_test set m_name=? where m_no=?";
        try {
            con = DBManager.connect();
            ps=con.prepareStatement(sql);

            ps.setString(1, request.getParameter("name"));
            ps.setInt(2, Integer.parseInt(request.getParameter("num")));

            if (ps.executeUpdate() == 1) {
                System.out.println("update success");
            }


        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con, ps, null);
        }

    }

}
