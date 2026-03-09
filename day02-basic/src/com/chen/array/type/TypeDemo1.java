package com.chen.array.type;

public class TypeDemo1 {
    public static void main(String[] args) {


    }
    //需求:接收各种类型的数据运算
    public static double print(int a,int b,double c,char d){ //double是最大的数据类型
        return a+b+c+d;
    }
    public static int calc(byte a,byte b){      //byte会自动转换成int类型进行运算,所以要用int类型接收
        return a+b;
    }
}
