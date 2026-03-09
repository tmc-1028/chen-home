package com.chen.object;

public class Test {
    public static void main(String[] args) {
        Star s1=new Star();
        s1.name="张三";
        s1.age=18;
        s1.height=1.7;
        s1.weight=80.5;
        s1.gender="男";
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.height);
        System.out.println(s1.weight);
        System.out.println(s1.gender);
        System.out.println("------------------------------------------------");
        //创建对象，存储王源的数据
        Star s2=new Star();
        s2.name="王源";
        s2.age=18;
        s2.height=1.7;
        s2.weight=80.5;
        s2.gender="男";
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.height);
        System.out.println(s2.weight);



    }
}
