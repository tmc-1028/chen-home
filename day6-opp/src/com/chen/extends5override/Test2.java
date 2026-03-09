package com.chen.extends5override;

public class Test2 {
    public static void main(String[] args) {
        Student student = new Student("chen",18,'男');
        System.out.println(student.toString());

    }
}

class Student  extends Object {
    private String name;
    private int age;
    private char sex;


    public Student() {
    }


    public Student(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public char getSex() {
        return sex;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", sex=" + sex +
                '}';
    }

}
