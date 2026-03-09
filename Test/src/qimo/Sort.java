package qimo;

import java.util.Scanner;

public class Sort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 读取整数个数
        int n = scanner.nextInt();

        // 创建数组存储输入的整数
        int[] arr = new int[n];

        // 读取n个整数
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // 使用冒泡排序进行排序（从小到大）
        bubbleSort(arr);

        // 输出排序后的结果
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        scanner.close();
    }

    // 冒泡排序方法
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        // 外层循环控制排序轮数
        for (int i = 0; i < n - 1; i++) {
            // 内层循环进行相邻元素比较和交换
            for (int j = 0; j < n - 1 - i; j++) {
                // 如果前一个元素大于后一个元素，则交换
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}

