
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<html>
<head>
  <title>BMI 결과</title>

  <style>
.bmiContainer {
  margin: 0;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: #f2f4f7;
  font-family: Arial, sans-serif;
}

    .bmi {
      background: white;
      padding: 40px 50px;
      border-radius: 12px;
      box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
      text-align: center;
      width: 320px;
    }

    .bmiH1 {
      margin-bottom: 25px;
    }

    .bmiH3 {
      font-weight: normal;
      margin: 15px 0;
    }


    button {
      width: 100%;
      padding: 12px;
      margin-top: 20px;
      border: none;
      border-radius: 6px;
      background: #4a90e2;
      color: white;
      font-size: 16px;
      cursor: pointer;
    }

    button:hover {
      background: #357bd8;
    }

.result-box{
  text-align:left;
  margin:10px 0;
  font-size:16px;
}

.result-box span{
  font-weight:bold;
}
  </style>

</head>

<body>
<div class="bmiContainer">
<div class="bmi">

  <h1 class="bmiH1">BMI 결과</h1>
  <h3 class="bmiH3">
    <div class = "items first">


      <img id = "img" style ="width: 200px " src ="imgFile/${bean.imgF}">

    </div>
  </h3>


  <div class="result-box">
    이름 : <span>${bean.name}</span>
  </div>

  <div class="result-box">
    키 : <span>${bean.length} cm</span>
  </div>

  <div class="result-box">
    체중 : <span>${bean.weight} kg</span>
  </div>

  <div class="result-box">
    BMI : <span>${bean.value}</span>
  </div>

  <div class="result-box">
    결과 : <span>${bean.result}</span>
  </div>

  <button onclick = "location.href='/TAG'">
  다시하기
  </button>
</div>
</div>
</body>
</html>