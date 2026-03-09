package com.chen.extends6constructor;
 //父类
  //继承的好处:1.代码复用 2.减少了重复代码
public class People {
    private String name;
    private char sex;


    public People(String name,char sex){
        System.out.println("父类有参构造");
        this.name=name;
        this.sex=sex;
    }

    public People(){
        System.out.println("父类无参构造");
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public char getSex() {
        return sex;
    }
    public void setSex(char sex) {
        this.sex = sex;
    }

}
