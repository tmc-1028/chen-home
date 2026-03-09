package com.chen.n.demo;

public class test1 {

    public static void main(String[] args) {
        findAndPrintPrimes();
    }

    public static void findAndPrintPrimes() {
        int primeCount = 0;

        System.out.println("101-200之间的素数:");
        System.out.println("========================");

        for (int num = 101; num <= 200; num++) {
            if (isPrime(num)) {
                System.out.printf("%3d ", num); // 格式化输出
                primeCount++;

                // 每行显示10个数字
                if (primeCount % 10 == 0) {
                    System.out.println();
                }
            }
        }

        System.out.println("\n========================");
        System.out.println("素数总个数: " + primeCount);
    }

    /**
     * 判断一个数是否为素数
     * @param number 待判断的数
     * @return true表示是素数，false表示不是素数
     */
    public static boolean isPrime(int number) {

        if (number % 2 == 0) {
            return false;
        }

        // 只需检查到平方根
        for (int i = 3; i <= Math.sqrt(number); i += 2) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}

