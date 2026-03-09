package com.chen.array;

public class ArrayDemo2 {

    public static void main(String[] args) {
        int source [] = {10, 20, 30, 40, 50};
              printMax(source);
    }
    //需求:利用数组求最值
    public static void printMax(int[] array){
        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println("最大值是:" + max);
    }
}
