package com.chen.innerclass2;

public class Outer {
    //静态内部类：外部类本身持有，跟对象无关
    public static class Inner{

        public void show() {
            System.out.println("show方法执行了");
        }
    }
}
