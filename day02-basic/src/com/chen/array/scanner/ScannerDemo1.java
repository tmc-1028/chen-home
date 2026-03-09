package com.chen.array.scanner;

import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
        printSquare();

    }
    //需求:我是一个零基础小白,请帮我写一个程序,让用户输入一个数字,并输出这个数字的平方
    public static void printSquare(){
        Scanner sr = new Scanner(System.in);
        System.out.println("请输入一个数字:");
        int number = sr.nextInt();
        System.out.println(number*number);
        sr.close();
        return;

    }
}
