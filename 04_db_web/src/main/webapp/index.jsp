<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link rel="stylesheet" href="css/css.css">
    <script>
        function upResName(no, namee){
            let name = prompt('edit name?', namee);

            if(name !="" && name!=null){
                location.href ='up?pk='+no+'&n='+name;
            }

        }
        function delRes(nooo){
            let ok = confirm('ㄹㅇ?');
            if(ok){
                location.href= 'del?no='+nooo;
            }

        }
    </script>

</head>
<body>

<div class="add-res">
    <form action="show" method="post" enctype="multipart/form-data">
        <input type="text" name="n" placeholder="name"><br>
        <input type="text" name="p" placeholder="place"><br>
        <input type="file" name="img"> <br>
        <button> Add</button>

    </form>

</div>

<hr>
        <div class="res-wrap">
    <c:forEach var="r" items="${restaurants}">
        <div class="res-card">
            <div style="position: relative;">
                <img src='/upload/${r.img}'><button onclick="delRes('${r.no}')" style="position: absolute; top:0; right:0;">x</button></div>
            <div>${r.name} <button onclick="upResName('${r.no}','${r.name}')">edit</button></div>
            <div>${r.place}</div>
        </div>
    </c:forEach>
        </div>


</body>
</html>