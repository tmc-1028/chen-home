package com.chen.demo;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        JD[] jds = new JD[4];
        jds[0]=new TV("暴风电视",true);
        jds[1]=new WashMachine("美的洗衣机",true);
        jds[2]=new Lamp("LED灯泡",true);
        jds[3]=new Air("格力空调",true);

        //创建智能系统控制对象,控制每个家电的开和关
        SmartHomeControl  smartHomeControl = SmartHomeControl.getInstance() ;
        //控制电视机
      //  smartHomeControl.control(jds[0]);
        //提示用户操作，a.展示全部设备的情况b.让用户选择设备进行操作
        while (true) {
            smartHomeControl.printAllJDStatus(jds);
            System.out.println("请选择需要操作的设备：");
            Scanner sc = new Scanner(System.in);
            String command = sc.next();
            switch (command){
                case "1":
                    smartHomeControl.control(jds[0]);
                    break;
                case "2":
                    smartHomeControl.control(jds[1]);
                    break;
                case "3":
                    smartHomeControl.control(jds[2]);
                    break;
                case "4":
                    smartHomeControl.control(jds[3]);
                    break;
                case "exit":
                    System.out.println("退出app");
                    return;
                default:
                    System.out.println("输入错误，请重新输入");

            }
        }


    }
}
