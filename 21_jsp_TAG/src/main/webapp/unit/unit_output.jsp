
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
@font-face {
    font-family: 'CookieRun-Regular';
    src: url('https://cdn.jsdelivr.net/gh/projectnoonnu/noonfonts_2001@1.1/CookieRun-Regular.woff');
}

.unitContainer{
   font-family: 'CookieRun-Regular', sans-serif;

    background:#f4f6f8;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.divFirst{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 4px 10px rgba(0,0,0,0.1);
    width:280px;
}

.unitH1{
    font-size:20px;
    font-weight:bold;
    margin-bottom:15px;
    text-align:center;
}

.unitForm{
    font-weight:bold;
    margin-top:10px;
    margin-bottom:5px;
    text-align:center;
}


.unitBtn{
    width:100%;
    padding:10px;
    margin-top:10px;
    border:none;
    background:#4CAF50;
    color:white;
    font-size:15px;
    border-radius:5px;
    cursor:pointer;
}

.unitBtn:hover{
    background:#45a049;
}
</style>

</head>
<body>
	<div class="unitContainer">
	<div class="divFirst" style="background-color: ${unit.color};">
		<h1 class="unitH1">변환 결과</h1>
			<div class="unitForm">
				<div class="unitInput">${unit.num}<span style ="color:${unit.unitColor};">${unit.unitFrom}</span></div>
				<div class="unitInput">↓</div>
				<div class="unitInput">${unit.result}<span style ="color:${unit.unitColor};">${unit.unitResult}</span></div>
		
				<button class="unitBtn" onclick="location.href='/TAG'">돌아가기</button>
			</div>
	</div>



	</div>
</body>
</html>