package com.chen.n.loop;

public class forDemo1 {
    public static void main(String[] args) {
        System.out.println(print(10));
    }
    public static int  print(int n) {
        int sum = 0;
        for(int j=1;j<=n;j+=2)
        {
            sum+=j;
         }
        return sum;
    }
}
