package com.chen.abstract3;

public  abstract  class People {
    //模版方法
    public void write()
    {
        System.out.println("\t\t\t<<我的爸爸>>");
        System.out.println("\t我爸爸和我是典型的中式父子关系,好像不是真正的父子");
        writeMain();
        System.out.println("\t你的爸爸是这样的吗");

    }

   // 抽象方法:交给子类去实现
    public abstract void writeMain();
}
