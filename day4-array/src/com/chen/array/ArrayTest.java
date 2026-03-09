package com.chen.array;

public class ArrayTest {
 public    static void main(String[] args) {
        start(5);


    }
    public static void start(int n){
        //定义一个二维数组存储数字列表
        int[][] array = new int[n][n];
        //2.遍历二维数组，给二维数组赋值
        int count = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                array[i][j] = count++;
            }

        }
        printArray(array);
        System.out.println("-----------------------------------");
        shuffle(array);
        printArray(array);

    }
    //3.打印二维数组
    public static void printArray(int[][] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }

    //4.打乱二维数组中的元素顺序
    public static void shuffle(int[][] array){
         for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                int index = (int)(Math.random() * array.length);
                int p=(int)(Math.random() * array.length);
                int temp = array[i][j];
                array[i][j] = array[index][p];
                array[index][p] = temp;
            }
        }
    }

}