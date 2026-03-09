package com.chen.innerclass;

public class InnerClassDemo1 {

    public static void main(String[] args) {
        //成员内部类格式
        Outer.Inner inner = new Outer().new Inner();
        inner.show();
    }
    class Peoople{
        private int HeatBeat=100;
        public class Heart{

        }
    }
}
