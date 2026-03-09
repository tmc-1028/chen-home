package com.chen.interface3;

public class Test {
    public static void main(String[] args) {
        Student[] allStudents = new Student[10];
        allStudents[0] = new Student("张三",'男',90);
        allStudents[1] = new Student("李四",'女',80);
        allStudents[2] = new Student("王五",'男',70);
        allStudents[3] = new Student("赵六",'女',60);
        allStudents[4] = new Student("孙七",'男',50);
        allStudents[5] = new Student("周八",'女',40);
        allStudents[6] = new Student("吴九",'男',30);
        allStudents[7] = new Student("赵敏",'女',100);
        allStudents[8] = new Student("周杰伦",'男',90);
        allStudents[9] = new Student("王伟",'男',80);

     //3.提供两套业务实现方案，支持灵活切换(解耦合）：面向对象编程
     //    --定义一个
        ClassDataInter cdi = new ClassDataInterImpl2(allStudents);
        cdi.printAllStudentInfos();
        cdi.printAverageScore();
    }
}
