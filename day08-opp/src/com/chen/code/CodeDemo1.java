package com.chen.code;

import java.util.Arrays;

public class CodeDemo1 {
    public static String name;
    public static String[] cards=new String[54];
    //静态代码块，优先加载，静态代码块只执行一次，与类一起
    static{
        System.out.println("====静态代码块执行===");
        name = "chen";
        //保证只初始化一次，不浪费资源
        cards[0] = "大王";
        cards[1] = "小王";
    }
    public static void main(String[] args) {
        System.out.println("====main方法执行===");
        System.out.println(name); // chen
        System.out.println(Arrays.toString(cards));

    }

}
