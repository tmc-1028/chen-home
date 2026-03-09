package com.itheima.variable;

public class VariableDemo1 {
    public static void main(String[] args) {

        printHelloWorld();
    }
    public static void printHelloWorld() {
        int a=0b1001;  // 二进制 9(十进制) 必须用0b开头
        System.out.println(a);
        int b=0XFA;  // 十六进制 250(十进制)必须用0x开头
        System.out.println(b);
        int c=010;  //八进制 8(十进制)必须用0开头
        System.out.println(c);
    }
}
