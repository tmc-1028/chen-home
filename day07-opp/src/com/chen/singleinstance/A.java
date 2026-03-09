package com.chen.singleinstance;

public class A {
    //2.定义一个静态变量,用于基于本类的一个唯一对象.
    private static final A a = new A();

    //1.私有化构造器,确保单例对象不能创建对象,单例才有可能
    private  A(){

    }
    public static A getInstance(){
        return a;
    }

}
