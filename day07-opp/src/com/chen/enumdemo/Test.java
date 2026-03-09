package com.chen.enumdemo;

public class Test {
    public static void main(String[] args) {
        A a1=A.X;   //
        System.out.println(a1);  //X

        A a2=A.Y;
        System.out.println(a2.toString()); //枚举名,重写toString()方法

        System.out.println(a1.name());  //枚举值

        System.out.println(a1.ordinal());   //索引
        System.out.println(a2.ordinal());
    }
}
