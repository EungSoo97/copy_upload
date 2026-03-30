package com.es.board.account;

import com.es.board.main.DBManager;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountM {
    public static final AccountM AM = new AccountM();

    private AccountM() {}

    public boolean loginCheck(HttpServletRequest request) {
        AccountDTO user = (AccountDTO) request.getSession().getAttribute("user");
        if(user != null){
            request.setAttribute("loginPage", "jsp/account/loginOK.jsp");
            return true;
        }else{
            request.setAttribute("loginPage", "jsp/account/login.jsp");
            return false;
        }
    }

    public void login(HttpServletRequest request) {
        String id = request.getParameter("id");
        String pw = request.getParameter("pw");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from login_test where l_id=?";

        try {
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, id);
            rs = ps.executeQuery();
            String msg = null;
            if (rs.next()) {
                if(rs.getString("l_pw").equals(pw)){
                    // 아이디 패스워드 일치 로그인 성공
                    System.out.println("로그인 성공");
                    msg = "로그인 성공";

                    AccountDTO accountDTO = new AccountDTO();
                    accountDTO.setId(rs.getString("l_id"));
                    accountDTO.setPw(rs.getString("l_pw"));
                    accountDTO.setName(rs.getString("l_name"));

                    HttpSession hs = request.getSession();
                    hs.setAttribute("user", accountDTO);
                    hs.setMaxInactiveInterval(5 * 60);

                    //request.setAttribute("user", accountDTO);

                }else{
                    // 비밀번호 불일치
                    System.out.println("비번 에러");
                    msg = "비번 에러";
                }

            }else{
                // 아이디 없음
                System.out.println("유저 없음");
                msg = "유저 없음";
            }

            request.setAttribute("msg", msg);

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,rs);
        }


    }

    public void logOut(HttpServletRequest request) {
        HttpSession session = request.getSession();
//        session.invalidate();
        session.removeAttribute("user");
//        session.setAttribute("user", null);

    }

    public boolean deleteUser(HttpServletRequest request) {
        
        AccountDTO user = (AccountDTO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "delete login_test where l_id=?";
        try {
            if (user.getPw().equals(request.getParameter("pw"))) {
                con = DBManager.connect();
                ps = con.prepareStatement(sql);
                ps.setString(1, user.getId());

                if (ps.executeUpdate() == 1) {
                    System.out.println("delete success");
                    logOut(request);
                    return true;
                } else {
                    return false;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }
        return false;
    }

    public void editUser(HttpServletRequest request) {
        AccountDTO user = (AccountDTO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement ps = null;


        String sql = "update login_test set l_pw=?, l_name=? where l_id=?";
        String pw = request.getParameter("pw");
        String name = request.getParameter("name");
        try {
                con = DBManager.connect();
                ps = con.prepareStatement(sql);

                ps.setString(1, pw);
                ps.setString(2, name);
                ps.setString(3, user.getId());

                if (ps.executeUpdate() == 1) {
                    System.out.println("update success");
                    // 로그인 다시
//                    login(request);
                    // 세션 업데이트
                    user.setPw(pw);
                    user.setName(name);

                }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }

    }
}
