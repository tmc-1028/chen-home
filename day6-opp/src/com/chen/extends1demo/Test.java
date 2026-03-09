package com.chen.extends1demo;

public class Test {
    public static void main(String[] args) {
        Teacher t=new Teacher();
        t.setName("小王");
        t.setSex('男');
        t.setSkill("java,前段,大数据");
        System.out.println("老师姓名:"+t.getName());
        System.out.println("老师性别:"+t.getSex());
        System.out.println("老师技能:"+t.getSkill());
    }
}
