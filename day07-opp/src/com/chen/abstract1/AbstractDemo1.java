package com.chen.abstract1;

public class AbstractDemo1 {
    public static void main(String[] args) {
        B b=new B();
        b.show();
        b.show1();
        b.setAge(18);
        System.out.println(b.getName());
        System.out.println(b.getAge());

    }
}
