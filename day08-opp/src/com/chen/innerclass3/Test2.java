package com.chen.innerclass3;

public class Test2 {
    public static void main(String[] args) {
        Swim s1=new Swim() {
            @Override
            public void swimming() {
                System.out.println("老师游泳贼溜🏊‍");
            }
        };
        start(s1);
        System.out.println("====================");
        Swim s2=new Swim() {
            @Override
            public void swimming() {
                System.out.println("学生游泳贼秀🏊‍");
            }
        };
        start(s2);
    }

        public static void start(Swim s1){
            System.out.println("开始执行");
            s1.swimming();
            System.out.println("结束执行");
        }




    interface Swim{
        void swimming();
    }
}
