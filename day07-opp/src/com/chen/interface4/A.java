package com.chen.interface4;

public interface A {

    //默认方法
      default void go(){
          System.out.println("go方法执行了");
          show();
     }
     //私有方法
     private void show(){
         System.out.println("show方法执行了");
     }
     //静态 方法
      static void run(){
          System.out.println("run方法执行了");

      }


}
