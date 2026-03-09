package com.chen.array.operator;

import java.util.Scanner;

public class OperatorDemo2 {
    public static void main(String[] args) {
        //请输入年龄,性别,身高和体重
        System.out.println("请输入年龄:");
        int age = new Scanner(System.in).nextInt();
        System.out.println("请输入性别:");
        char sex = new Scanner(System.in).next().charAt(0);
        System.out.println("请输入身高:");
        double height = new Scanner(System.in).nextDouble();
        System.out.println("请输入体重:");
        double weight = new Scanner(System.in).nextDouble();
        double bmi = printBMI(height,weight);
        System.out.println("您的BMI值为:"+bmi);
        System.out.println("您的BMR值为:"+printBMR(height,weight,age,sex));


    }
    //需求:用户输入年龄,性别,身高和体重,分别用两个方法计算出用户的BMI和BMR值
    public static double printBMI(double height,double weight){
        double bmi = weight/(height*height);
        System.out.println("BMI:"+bmi);
        return bmi;}

    public static double printBMR(double height,double weight,int age,char sex){
        double bmr = 66 + (13.7 * weight) + (5 * height) - (6.8 * age);
        return bmr;

        }

}


