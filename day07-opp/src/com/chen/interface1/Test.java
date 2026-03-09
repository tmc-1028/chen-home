package com.chen.interface1;

public class Test {
    public static void main(String[] args) {
        C c = new C();
        c.run();
        System.out.println(c.go());
        c.play();

    }
}
class C implements A,B{


    @Override
    public void run() {
        System.out.println("C类实现A接口的run方法");

    }

    @Override
    public String go() {
        return "gogogo出发了";
    }

    @Override
    public void play() {
        System.out.println("C类实现B接口的play方法");


    }
}
