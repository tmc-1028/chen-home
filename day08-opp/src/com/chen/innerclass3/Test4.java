package com.chen.innerclass3;


import java.util.Arrays;

public class Test4 {
    //目标：完成给数组排序
    public static void main(String[] args) {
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
        Arrays.sort(students, (Student o1, Student o2)->{
            return o1.getAge() - o2.getAge();
        });






        //遍历并输出
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);

        }

    }

}
