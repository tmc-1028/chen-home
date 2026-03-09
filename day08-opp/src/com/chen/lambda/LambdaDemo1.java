package com.chen.lambda;

public class LambdaDemo1 {
    public static void main(String[] args) {
        Swim s=new Swim() {
            @Override
            public void swimming() {
                System.out.println("老师游泳贼溜🏊‍");
            }
        };
        s.swimming();

        Swim s1=()->{
            System.out.println("老师游泳贼溜🏊‍");
        };
        s1.swimming();




    }


    @FunctionalInterface
    interface  Swim{
        void swimming();
    }
}
