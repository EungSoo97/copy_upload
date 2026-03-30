package com.es.board.movie;

import com.es.board.main.DBManager;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieM {

    public static final MovieM MOVIEM = new MovieM();

    private MovieM() {}

    private ArrayList<MovieDTO> movies;

    public void showAllMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from movie_test";
        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            MovieDTO movieDTO = null;
            movies = new ArrayList<>();
            while(rs.next()){
                movieDTO = new MovieDTO();
                movieDTO.setNo(rs.getInt("m_no"));
                movieDTO.setTitle(rs.getString("m_title"));
                movieDTO.setActor(rs.getString("m_actor"));
                movieDTO.setImg(rs.getString("m_img"));
                movieDTO.setStory(rs.getString("m_story"));

                movies.add(movieDTO);
            }
            request.setAttribute("movies", movies);
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,rs);
        }


    }

    public void addMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        String sql = "insert into movie_test values(movie_test_seq.nextval,?,?,?,?)";
        String path = "C:\\es\\dbws_intellij\\upload\\movieFile";

        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());
            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String fileName = mr.getFilesystemName("file");

            story = story.replaceAll("\r\n", "<br>");

            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, fileName);
            ps.setString(4, story);

            if (ps.executeUpdate() == 1) {
                System.out.println("add success");
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }


    }

    public void delMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "delete movie_test where m_no=?";
        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("no"));
            if (ps.executeUpdate() == 1) {
                System.out.println("delete success");
            }


        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }

    }

    public void getMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from movie_test where m_no=?";
        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("no"));

            rs = ps.executeQuery();

            MovieDTO movieDTO = null;

            if(rs.next()){
                movieDTO = new MovieDTO();
                movieDTO.setNo(rs.getInt("m_no"));
                movieDTO.setTitle(rs.getString("m_title"));
                movieDTO.setActor(rs.getString("m_actor"));
                movieDTO.setImg(rs.getString("m_img"));
                movieDTO.setStory(rs.getString("m_story"));
            }
            request.setAttribute("movie", movieDTO);

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,rs);
        }

    }

    public void upMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_story=? where m_no=?";

        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);

            String title = request.getParameter("title");
            String story = request.getParameter("story");
            String actor = request.getParameter("actor");
            String no = request.getParameter("no");

            story = story.replaceAll("\r\n", "<br>");

            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, story);
            ps.setString(4, no);

            if (ps.executeUpdate() == 1) {
                System.out.println("update success");
            }


        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }


    }

    public void upMovie2(HttpServletRequest request) {

        Connection con = null;
        PreparedStatement ps = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_img=?, m_story=? where m_no=?";
        String path = "C:\\es\\dbws_intellij\\upload\\movieFile";

        try{
            con = DBManager.connect();
            ps = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());
            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String newImg = mr.getFilesystemName("newImg");
            String img = newImg;
            String oldImg = mr.getParameter("oldImg");
            if(newImg == null){
                img = oldImg;
            }
            String no = mr.getParameter("no");

            request.setAttribute("noo", no);

            story = story.replaceAll("\r\n", "<br>");

            ps.setString(1, title);
            ps.setString(2, actor);
            ps.setString(3, img);
            ps.setString(4, story);
            ps.setString(5, no);


            if (ps.executeUpdate() == 1) {
                System.out.println("edit success");
                if(newImg != null){
                    File f = new File(path + "/" + oldImg);
                    f.delete();

                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }finally {
            DBManager.close(con,ps,null);
        }



    }

    public void paging(int pageNum, HttpServletRequest request) {
        request.setAttribute("currentPage", pageNum);
        int total = movies.size();
        int cnt = 3;

        int totalPage = (int) Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        int start = total - (cnt * (pageNum - 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<MovieDTO> items = new ArrayList<>();

        for(int i = start-1; i > end; i--){
            items.add(movies.get(i));
        }

        request.setAttribute("movies", items);

    }
}
