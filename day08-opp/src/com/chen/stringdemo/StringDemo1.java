package com.chen.stringdemo;

import java.util.Scanner;

public class StringDemo1 {
    public static void main(String[] args) {
        //简易版的登录
        String loginname = "admin";
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String name = sc.next();
        if( loginname.equals(name)){
            System.out.println("成功");}
            else {
                System.out.println("失败");
            }
        System.out.println("========================");
           //13319685772->133****5772
        String phone = "13319685772";
            String newPhone = phone.substring(0,3) + "****" + phone.substring(7);
            System.out.println(newPhone);
        }







    }

