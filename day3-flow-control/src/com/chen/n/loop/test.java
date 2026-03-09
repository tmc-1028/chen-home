package com.chen.n.loop;
import java.util.Scanner;

public class test{
    public static void main(String[] args) {
        /*****start*****/
        System.out.println("欢迎使用中国人民银行ATM取款机");
        Scanner input=new Scanner(System.in);
        int a=1000;
        while(true){
            System.out.print("输入取款金额：");
            int money=input.nextInt();
            if(money>a) {
                System.out.println("目前余额：" + a + "无法满足您的取款需求！");
                continue;
            }


                a-=money;

                    System.out.print("剩余金额：" + a + "，" + "是否继续（'1'：结束，'2'：继续）：");
                    int n = input.nextInt();
                    System.out.println();
                    if (n == 1) {
                        System.out.println("取款结束");
                        break;


                }

        }






        /*****end*****/
    }
}