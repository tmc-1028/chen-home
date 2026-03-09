package com.chen.array.operator;

public class OperatorDemo1 {
    public static void main(String[] args) {
        //System.out.println(printMAx(1, 2, 3));
        System.out.println(printGirlFriend(170, 20));
        System.out.println(printGirlFriend1(160, 20));
    }
    public static int printMAx(int a,int b,int c){
        return a>b?(a>c?a:c):(b>c?b:c);}
    //需求:用逻辑预算符,找一个女朋友,要不身高超过165,要不年龄超过18
    public static boolean printGirlFriend(int height,int age){
        return height>165||age>18;

        }
        //需求:找一个女朋友,要求:年龄大于18,身高大于165
    public static boolean printGirlFriend1(int height,int age){
        return height>165&&age>18;
    }
    //需求:用逻辑运算符逻辑异或举一个例子,让我更好了解逻辑异或
    public static boolean printGirlFriend2(int height,int age){
        return height>165^age>18;
         }


}

