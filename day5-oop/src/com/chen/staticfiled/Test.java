package com.chen.staticfiled;

public class Test {
    public static void main(String[] args) {
        //类名.静态变量（类变量）（推荐）
        Student.name="汤圆";
        System.out.println(Student.name); //汤圆
        //2.对象名.静态变量(不推荐)
        Student s1=new Student();
        s1.name="小王";

        Student s2=new Student();
        s2.name="苗壮";
        System.out.println(s1.name);//苗壮
        System.out.println(s2.name);//苗壮
        s1.age=18;
        System.out.println(s1.age);//18
        s2.age=23;
        System.out.println(s2.age);//23
    }
}
