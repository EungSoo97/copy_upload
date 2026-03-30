package com.es.sc;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Model {
    public static void make(HttpServletRequest request, HttpServletResponse response) {
        String bbb = "zzz";
        request.setAttribute("b", bbb);
        request.getParameter("a");
        // param, attr
    // 특성 third에서 못씀.

    // session, cookie
        String ccc = "세션~~!";
        HttpSession hs = request.getSession();
        hs.setAttribute("c", ccc);
        hs.setMaxInactiveInterval(10); // 10 초

        // 서버와 클라이언트 연결상태 (접속한거)
        // 연결만 살아 있으면 이 사이트 어디서든 사용 가능

        // 연결 끊어지면 못씀 (접속 종료 / 브라우저 다 닫은거)
        // 세션 유지 시간 (기본 30분)

        // 유지시간 이내에 '요청' 등이 일어나지 않으면 죽음
        // 시간 내에 '요청' 등 작업을 하면 갱신됨(유지 시간 초기화)


        // cookie

        // 사용자 컴퓨터에 파일로 저장.
        // 브라우저를 꺼도, 접속을 끊어도, 재부팅을 해도 살아 있음

        // 시간제한 걸 수 있음.

        String ddd = "쿠키~~";
        Cookie coo = new Cookie("d", ddd);
        coo.setMaxAge(5*60); // 5분
        response.addCookie(coo);

        /*  parameter v에서 만든 값 html , jsp get 요청 만든 문자열  form -> input name

        -String , string [], _chkbox
        req에 실려서 전송.

        - 값 읽을때
        -java : req.getParameter ("이름")
        - EL : ${param.이름}


        attr - M에서 만든다  java에
          - object  다 됨.
          - req에 실려서 전송 .
        -값 읽을 때
        java - req.getAttribute("이름")
        EL : ${이름}





        *
        *
        *
        * */



    }
    public static void printSC(HttpServletRequest request){
        // session.attr - java (M,c ) --서버 클라이언트 연결상태에 담김
        // object / 시간 제한 (30분
        // )

        // 값 읽을때

        //java : req.getSession().get Attribute ("이름")
        // el : ${이름} / $ {session.Scope.이름 }


        //HttpSession hs = request.getSession();
        Object session = request.getSession().getAttribute("c");
        System.out.println(session);


        /*
         *  cookie  - java 에서 만든 값
         *  값 읽을때
         *    EL : ${cookie.쿠키이름.value }
         *    java :
         *
         *
         *
         * */
        Cookie[] cookies = request.getCookies();
        for(Cookie cookie : cookies){
            System.out.println(cookie.getName());
            if(cookie.getName().equals("d")){

                System.out.println(cookie.getValue());
            }


        }


    }
}
