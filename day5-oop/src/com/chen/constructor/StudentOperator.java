package com.chen.constructor;

public class StudentOperator {
    private Student s;
    //提供一个有参数的构造方法
    public StudentOperator(Student s){
        this.s = s;
    }
    //提供方法，打印学生对象的总成绩
    public void printScore(){
        System.out.println(s.getName()+"的总成绩是:"+(s.getChinese()+s.getMath()));


    }
    //提供方法，打印学生对象的平均成绩
    public void printAvg(){
        System.out.println(s.getName()+"的平均成绩是:"+(s.getChinese()+s.getMath())/2);

    }

}
