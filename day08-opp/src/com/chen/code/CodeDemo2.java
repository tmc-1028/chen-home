package com.chen.code;

public class CodeDemo2 {
    private String name; //实例属性，无static修饰
    private String[] direction=new String[4];
    //实例代码块，无static 修饰,属于对象， 每创建一个对象，就会执行一次
    {
        System.out.println("====实例代码块执行了===");
        name="张三";
        direction[0]="东";
        direction[1]="南";
        direction[2]="西";
        direction[3]="北";

    }
    public static void main(String[] args) {
        System.out.println("====main方法执行了===");
        CodeDemo2 c1 = new CodeDemo2();
        CodeDemo2 c2 = new CodeDemo2();
        System.out.println(c1.name);
    }

}
