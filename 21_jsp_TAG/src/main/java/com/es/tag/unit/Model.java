package com.es.tag.unit;


import javax.servlet.http.HttpServletRequest;
import java.text.DecimalFormat;

public class Model {
    public static void calc(HttpServletRequest request) {
        String finResult="";
        String numResult="";

        double result = 0;
        String unit = request.getParameter("unit");
        String unitResult = "";
        String unitFrom = "";
        DecimalFormat df = new DecimalFormat("#.#");
        String color ="";
        String unitColor="";
        double nums = Double.parseDouble(request.getParameter("num"));

        if(unit.equals("length")){
            result = nums / 2.54;
            unitFrom = "cm";
            unitResult = "inch";
            color = "#FFB3BA";
            unitColor = "red";
        }else if(unit.equals("area")){
            result = nums / 3.3058;
            unitFrom = "㎡";
            unitResult = "평";
            color = "#BAE1FF";
            unitColor = "blue";
        }else if(unit.equals("temp")){
            result = (nums * 9 / 5) + 32;
            unitFrom = "&deg;C";
            unitResult = "&deg;F";
            color = "#FFFFBA";
            unitColor = "orange";

        }else if(unit.equals("speed")){
            result = nums * 0.621371;
            unitFrom = "km/h";
            unitResult = "mi/h";
            color = "#BAFFC9";
            unitColor = "green";

        }
        finResult = df.format(result);
        numResult = df.format(nums);

        UnitVO unitVO = new UnitVO(numResult, color, unitColor, unitFrom, finResult, unitResult);
        request.setAttribute("unit",unitVO);

    }
}
