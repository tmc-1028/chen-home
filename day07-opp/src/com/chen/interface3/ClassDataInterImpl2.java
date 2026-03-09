package com.chen.interface3;
//--定义第二套实现：实现接口：实现打印学生信息，以及男女人数，实现打印平均分（去掉最高分和最低分）
public class ClassDataInterImpl2 implements ClassDataInter{
    private Student[] students;
    public ClassDataInterImpl2(Student[] students) {
        this.students = students;
    }
    @Override
    public void printAllStudentInfos() {
        int manCount = 0;

        System.out.println("全班学生信息如下：");
        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            System.out.println(s.getName() + " " + s.getSex() + " " + s.getScore());
            if (s.getSex() == '男') {
                manCount++;
            }
        }
        System.out.println("全班共有" + manCount + "个男学生");
        System.out.println("全班共有" + (students.length - manCount) + "个女学生");

    }

    @Override
    public void printAverageScore() {
        double sum = 0;
        Student s = students[0];
        double max = s.getScore();
        double min = s.getScore();
        for (int i = 1; i < students.length; i++) {
            s = students[i];
            if (s.getScore() > max) {
                max = s.getScore();
            }
            if (s.getScore() < min) {
                min = s.getScore();
            }
            sum += s.getScore();
        }
        System.out.println("全班最高分是：" + max);
        System.out.println("全班最低分是：" + min);
        System.out.println("全班平均分是：" + (sum - max - min) / (students.length - 2));




    }
}
