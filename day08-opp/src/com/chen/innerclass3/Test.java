package com.chen.innerclass3;

public class Test {
    public static void main(String[] args) {
        Animal animal = new Animal(){
            @Override
            public void  cry() {
                System.out.println("我是一个没有名字的动物");
            }
        };

    }
}
