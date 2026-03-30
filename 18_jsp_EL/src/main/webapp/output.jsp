<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%--<%--%>
<%--  Student s = (Student)request.getAttribute("student");--%>

<%--%>--%>
<%--이름 : <%=  s.getName()%>--%>
<%--중간 : <%=  s.getMid()%>--%>
<%--기말 : <%=  s.getFin()%>--%>
<%--평균 : <%=  s.getAvg()%>--%>
<%--등급 : <%=  s.getGrade()%>--%>

<%--
    .jsp 파일에 자바를 쓰는 경우
    - 값 읽으려고
    - 조건문, 반복문
    - 출력형식 때문에 String.format()

    EL (Expression Languege)
    - 값 읽을 때
    - 연산자 사용 가능
    - import 필요 없음
    - 값이 없으면 넘어감. ??

    EL  - parameter 읽기  : ${param.이름}
        - attribute 읽기  : ${애트리뷰트 이름}
        - object 읽기     : ${이름.멤버 변수}

        기본형[] or ArrayList<>    : ${이름[인덱스]}
        객체[]                     : ${이름[인덱스].멤버변수}

--%>
<hr>
이름 : ${param.n} <br>
중간 : ${param.m} <br>
기말 : ${student.fin} <br>
평점 : ${student.avg} <br>
등급 : ${student.grade}<br>
<hr>

a : ${a}<br>
b : ${b}<br>
c : ${c[0]},${c[1]},${c[2]},${c[3]}<br>
d : ${d[0].grade},${d[1].name}<br>

<hr>
${students}<br>
${students[1].name},${students[0].grade}<br>
${students[2].name},${students[2].avg},${students[2].grade}<br>


</body>
</html>
