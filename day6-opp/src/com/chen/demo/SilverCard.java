package com.chen.demo;

public class SilverCard extends Card {
    public SilverCard(String carId, String name, String phone, double money) {
        super(carId, name, phone, money);
    }
    @Override
    public void consume(double money) {
        System.out.println("您当前消费余额:"+money);
        System.out.println("优惠后的价格:"+money*0.9);
        if(getMoney()< money*0.9){
            System.out.println("余额不足！");
            return;
        }

    }


}
