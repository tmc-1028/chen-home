package com.chen.constructor;

public class test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        s1.setSex('男');
        s1.setChinese(60.5);
        s1.setMath(50.5);
        System.out.println(s1.getName() + " " + s1.getAge());

        System.out.println("-----------------");
        Student s2 = new Student("苗壮", 18, '男', 90.5, 80.5);
        System.out.println(s2.getName() + " " + s2.getAge());
        System.out.println("-----------------");
        StudentOperator operator = new StudentOperator(s1);
        operator.printScore();
        operator.printAvg();






    }

}
