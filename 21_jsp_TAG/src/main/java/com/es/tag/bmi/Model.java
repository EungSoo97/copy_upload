package com.es.tag.bmi;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.text.DecimalFormat;

public class Model {
    public static void calc(HttpServletRequest request) throws IOException {

        String path =request.getServletContext().getRealPath("imgFile");
        System.out.println(path);


        MultipartRequest mr = new MultipartRequest(request, path,
                1024* 1024*20, "utf-8", new DefaultFileRenamePolicy()
        );

        String valueFin ="";
        String weight = "";
        String length = "";
        String name = mr.getParameter("name");
        double lengthD = Double.parseDouble(mr.getParameter("length"));
        double weightD = Double.parseDouble(mr.getParameter("weight"));
        double value = 0;
        String result = null;
        String imgF = mr.getFilesystemName("imgFile");
        System.out.println(imgF);
        DecimalFormat df = new DecimalFormat("#.##");





        value = weightD/((lengthD/100)*(lengthD/100));

        length = df.format(lengthD);
        weight = df.format(weightD);
        valueFin = df.format(value);
        if(value < 18.5){
            result = "저체중";
        }else if(value < 23){
            result = "정상";
        }else if(value < 25){
            result = "과체중";
        }else if(value < 30){
            result ="경도 비만";
        }else if(value < 35){
            result ="중도 비만";
        }else{
            result ="고도 비만";
        }


        Bean b = new Bean(name,length, weight,valueFin,result, path,imgF);
        request.setAttribute("bean",b);



    }
}
