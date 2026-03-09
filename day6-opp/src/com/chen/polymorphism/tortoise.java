package com.chen.polymorphism;

public class tortoise extends Animal {
    String name="乌龟";
    @Override
    public void run() {
        System.out.println("乌龟跑得慢");
    }
    public void eat()
    {
        System.out.println("乌龟吃吃吃");
    }
}
