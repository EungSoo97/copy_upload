<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>my page</h1>
<div class="info-wrap">
    <div class="info-row">
        <div>ID.</div>
        <div>${sessionScope.user.id}</div>
    </div>
    <div class="info-row">
        <div>PW.</div>
        <div>${sessionScope.user.pw}</div>
    </div>


    <div class="info-row">
        <div>NAME.</div>
        <div>${sessionScope.user.name}</div>
    </div>
    <div>
        <button class="movie-btn" onclick="location.href='user-login?type=e'">edit</button>

        <button class="movie-btn" onclick="deleteUser()">delete</button>

        <div class="confirm" style="display: none">
            your every data will be gone. are you sure? <br>
            <form action="user-login?type=D" method="post">
                <input type="password" name="pw"> <button class="movie-btn con">confirm</button>
            </form>
        </div>
    </div>
</div>
<script>
    function deleteUser(){
        //let ok = confirm("ㄹㅇ?");
        //if(ok){
        //   window.location= "user-login?type=d&id=${sessionScope.user.id}";
        //}
        document.querySelector('.confirm').style.display="block";
    }
</script>

</body>
</html>
