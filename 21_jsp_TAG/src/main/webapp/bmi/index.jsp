<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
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

        input {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            box-sizing: border-box;
        }

        input:focus {
            outline: none;
            border-color: #4a90e2;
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
    </style>

</head>
<body>
<div class="bmiContainer">
<form action="bmi" method="post" enctype="multipart/form-data">
    <div class="bmi">
        <h1 class="bmiH1">BMI 검사</h1>
        <h3 class="bmiH3">
            이름 <input name="name" placeholder="필수 2글자 이상"
                      required
                      minlength="2">
        </h3>
        <h3 class="bmiH3">
            키 cm
            <input name="length" placeholder="3글자 이상"
                   type="number"
                   required
                   step="0.1"
                   title="숫자만 입력하세요">


        </h3>
        <h3 class="bmiH3">체중 kg <input name="weight" placeholder="숫자만"
                         type="number"
                         required
                         step="0.1"
                         title="숫자만 입력하세요">
        </h3>

        <h3 class="items">
            사진
            <input type="file" name="imgFile">
        </h3>


        <button type="submit"> 계산</button>

    </div>


</form>
</div>
</body>
</html>