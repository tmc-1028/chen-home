package com.chen.constructor;

public class Student {
    private String name;
    private int age;
    private char sex;
    private double Chinese;
    private double Math;
    public Student(){
        System.out.println("无参构造方法");

    }
    public Student(String name,int age,char sex,double chinese,double math){
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.Chinese = chinese;
        this.Math = math;

        System.out.println("有参构造方法");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public char getSex() {
        return sex;
    }
    public void setSex(char sex) {
        this.sex = sex;
    }
    public double getChinese() {
        return Chinese;
    }
    public void setChinese(double chinese) {
        Chinese = chinese;
    }
    public double getMath() {
        return Math;
    }
    public void setMath(double math) {
        Math = math;
    }


}
