package com.es.el;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {
    public static void calc(HttpServletRequest request) {

        String name = request.getParameter("n");
        double mid = Double.parseDouble(request.getParameter("m"));
        double fin = Double.parseDouble(request.getParameter("f"));

        double avg = (mid + fin) /2;

        String grade = "F";

        if(avg >= 90){
            grade = "A";
        }else if(avg >= 80){
            grade = "B";
        }else if(avg >= 70){
            grade = "C";
        }

        Student student = new Student();
        student.setName(name);
        student.setMid(mid);
        student.setFin(fin);
        student.setAvg(avg);
        student.setGrade(grade);

        System.out.println(student);
        request.setAttribute("student", student);


        /// ////////////////////////////////////////////

        request.setAttribute("a", "asdfqeqr");
        request.setAttribute("b", 12);

        int[] ar = {3, 6, 9};
        request.setAttribute("c", ar);

        int[] ar2 = new int[5];
        Student[] ss = new Student[2];
        ss[0] = student;
        Student s1 = new Student();
        s1.setName("s1");
        s1.setMid(98);
        s1.setFin(96);
        s1.setAvg(99);
        s1.setGrade("A");
        ss[1] = s1;

        request.setAttribute("d", ss);

        /// //
        ArrayList<Student> students = new ArrayList<>();
        students.add(student);
        students.add(ss[0]);
        students.add(ss[1]);
        students.add(new Student("s2", 60,78,65,"c"));

        request.setAttribute("students", students);






    }
}
