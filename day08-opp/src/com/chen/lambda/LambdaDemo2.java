package com.chen.lambda;

import com.chen.innerclass3.Student;

import javax.swing.*;
import java.util.Arrays;

public class LambdaDemo2 {
    public static void main(String[] args) {
        test1();
        test2();


    }
    public static void test1(){
        Student[] students = new Student[6];
        students[0] = new Student("张三", 69, 180, '男');
        students[1] = new Student("王五", 58, 177, '女');
        students[2] = new Student("赵六", 47, 160, '男');
        students[3] = new Student("孙七", 36, 190, '女');
        students[4] = new Student("周八", 25, 189, '男');
        students[5] = new Student("吴九", 14, 170, '女');

        //public static <T> void sort(T[] a, Comparator<? super T> c)

//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
////                if (o1.getAge() > o2.getAge()) {
////                    return 1;
////                } else if (o1.getAge() < o2.getAge()) {
////                    return -1;
////                }
////                return 0;
////            }
//                return o1.getAge() - o2.getAge();
//            }

        //       });
        //lambda简化之后的代码
//        Arrays.sort(students, (Student o1, Student o2)->{
//            return o1.getAge() - o2.getAge();
//        });
        Arrays.sort(students, ( o1,  o2)-> o1.getAge() - o2.getAge());

        //遍历并输出
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);

        }
    }
    public static void test2(){
        JFrame win = new JFrame("登录窗口");
        win.setSize(300,200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        win.add( panel);

        JButton btn = new JButton("登录");
        panel.add(btn);
//        btn.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                 System.out.println("登录成功!");
//            }
//        });
        //lambda表达式


//简化版
        btn.addActionListener(e -> System.out.println("登录成功!"));


        win.setVisible(true);


    }

}

