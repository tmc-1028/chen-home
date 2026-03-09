package com.chen.n.branch;

public class ifDemo1 {
    public static void main(String[] args) {
        //printInfo(17);
        printInfo2();
    }

    public static void printInfo2(){
        int age = 20;
        if(age < 18){
            System.out.println("不可以投票");
        }
        else{
            System.out.println("可以投票");
        }
    }
}
