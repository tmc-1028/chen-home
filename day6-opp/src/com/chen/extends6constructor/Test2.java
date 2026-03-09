package com.chen.extends6constructor;

public class Test2 {
    public static void main(String[] args) {
        //也可以用set  方法赋值
        Teacher t=new Teacher( "张三", '男', "java");
        System.out.println(t.getName() + " " + t.getSex() + " " + t.getSkill());



    }
}
