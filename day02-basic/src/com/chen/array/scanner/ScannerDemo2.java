package com.chen.array.scanner;

import java.util.Scanner;

public class ScannerDemo2 {
    public static void main(String[] args) {
        //printInfo();
        printResult();
    }
    /// /需求:帮我定义一个方法,用户输入名字和年龄,然后打印出来
    public static void printInfo(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入名字:");
        String name = scanner.next();
        System.out.println("请输入年龄:");
        int age = scanner.nextInt();
        System.out.println("名字是:"+name+" 年龄是:"+age);
        scanner.close();
    }
    //需求:用三元运算符判断成绩是否挂科
    public static void printResult(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入成绩:");
        int score = scanner.nextInt();
        String result = score>=60?"通过":"挂科";
        System.out.println(result);
    }
}

