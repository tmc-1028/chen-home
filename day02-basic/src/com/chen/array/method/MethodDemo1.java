package com.chen.array.method;

import java.util.Random;

public class MethodDemo1 {
 public static void main(String[] args) {
     int sum =getSum(10,20);
     String verifyCode = getVerifyCode(4);
     System.out.println(verifyCode);
 }
 //帮我定义一个方法,求任意两个整数之和
 public static int getSum(int a,int b){
        int sum = a + b;
      return sum;
 }
 //帮我生成一个指定位数的验证码返回
    public static String getVerifyCode(int n){
        StringBuilder verifyCode = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            int number = random.nextInt(10);
            verifyCode.append(number);
        }
        return verifyCode.toString();
    }
}
