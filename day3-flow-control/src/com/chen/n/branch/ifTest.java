package com.chen.n.branch;

public class ifTest {
    public static void main(String[] args) {

        drive();
    }
    //目标:完成自动汽车驾驶程序的书写,以便可以根据红绿灯状态正确行驶
    public static void drive(){
        //假设有三种灯状态:红绿灯状态
        boolean red=false;
        boolean green=true;
        boolean yellow=false;
        if(red){
            System.out.println("红灯停");
        }else if(green){
            System.out.println("绿灯行");
        }else{
            System.out.println("黄灯等");
        }

    }

}
