package com.itheima.hello;

import java.util.Random;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello.World");
        printPrime();

    }
    //帮我生成一个方法,筛选出100以内的质数
    public static void printPrime(){
        for(int i = 2; i <= 100; i++){
            boolean flag = true;
            for(int j = 2; j < i; j++){
                if(i % j == 0){
                    flag = false;
                    break;
                }
            }
            if(flag){
                System.out.println(i);
            }
        }
    }





    }





