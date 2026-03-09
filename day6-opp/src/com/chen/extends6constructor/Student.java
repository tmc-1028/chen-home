package com.chen.extends6constructor;

public class Student {
    private String name;
    private int age;
    private String school;
    private char sex;


    public Student() {

    }

    public Student(String name, char sex, int  age) {
      this(name,sex,"上海",age);
    }


    public Student(String name, char sex, String school, int age) {
        this.name = name;
        this.sex = sex;
        this.school = school;
        this.age = age;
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

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", school='" + school + '\'' +
                ", sex=" + sex +
                '}';
    }
}
