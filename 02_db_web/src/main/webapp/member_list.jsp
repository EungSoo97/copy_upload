<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="css/member.css">
    <script>
        function deleteMember(nooo){
            let ok = confirm('ㄹㅇ?');
            if(ok){
                location.href = 'del?num='+nooo;
            }
        }
        function updateMemberName(nnn, nameee){
            let name = prompt('edit?', nameee);
            if(name != "" && name != null) {
                location.href = 'update?num=' + nnn + '&name=' + name;

            };

        }
    </script>
</head>
<body>
<div class="container">
    <div class="title">회원 목록</div>

    <div class="member-list">
        <c:forEach items="${members}" var="m">
            <div class="member-card">
                <div class="member-name">이름: <span onclick="updateMemberName('${m.no}','${m.name}')">${m.name}</span></div>
                <div class="member-age">나이: ${m.age}</div>

                <div class="btn-area">
                    <button onclick="deleteMember(${m.no})">삭제</button>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

</body>
</html>
