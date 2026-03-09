package com.chen.innerclass2;

public class InnerClassDemo2 {
    //静态内部类语法
    //创建对象： 外部类.静态内部类 对象名 = new 外部类.静态内部类();
    public static void main(String[] args) {
        Outer.Inner inner = new Outer.Inner();
        inner.show();
    }




}
