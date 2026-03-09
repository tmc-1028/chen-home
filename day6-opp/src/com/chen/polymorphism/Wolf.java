package com.chen.polymorphism;

public class Wolf extends Animal{
    String name="狼";
    @Override
    public void run() {
        System.out.println("🐺跑的贼溜--");
    }

    public void attack(){
        System.out.println("🐺咬人");
    }
}
