package com.chen.method1reference;

import java.util.Arrays;

public class Demo2 {
    public static void main(String[] args) {
        test1();
    }

    public static void test1() {
        Student[] students = new Student[6];
        students[0] = new Student("张三", 69, 180, '男');
        students[1] = new Student("王五", 58, 177, '女');
        students[2] = new Student("赵六", 47, 160, '男');
        students[3] = new Student("孙七", 36, 190, '女');
        students[4] = new Student("周八", 25, 189, '男');
        students[5] = new Student("吴九", 14, 170, '女');

        Student t=new Student();
        //Arrays.sort(students,(o1, o2)->t.conpareByHeight(o1, o2));
        Arrays.sort(students,t::conpareByHeight);



        //遍历并输出
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);

        }
    }
}