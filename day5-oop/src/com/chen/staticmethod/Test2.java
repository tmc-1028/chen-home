package com.chen.staticmethod;

public class Test2 {

        //设置一个静态变量
    public static int a = 10;
    //静态方法直接访问静态变量
    public static void print(){
        System.out.println(a);
    }
   public static void main(String[] args) {
        print();
    }



}
