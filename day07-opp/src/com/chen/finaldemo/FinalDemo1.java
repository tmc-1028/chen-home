package com.chen.finaldemo;

public class FinalDemo1 {

    //final 修饰静态成员变量,常量
    public static final double PI=3.14;
    public static void main(String[] args) {
        //3.final修饰变量,变量有且只能被赋值一次.
        /*
        变量有哪些?
        a.局部变量
        b.成员变量
           静态成员变量
           实例成员变量
        */
        final double rate=0.05;
        //rate=0.3;   //错误,不能被第二次赋值
        show(10);




    }
    public static void show(final int  age){
        // age=10;//错误,不能被第二次赋值

    }

}
//1.final修饰类,类不能被继承.
final class A{}
//class B extends A{}


//2.final修饰方法,方法不能被重写
class C{
       public final void show(){
        System.out.println("C show()");
    }

}
class D extends C{
//    @Override
//    public void show(){
//        System.out.println("D show()");
//    }
}
