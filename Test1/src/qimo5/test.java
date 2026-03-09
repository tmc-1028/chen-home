//package qimo5;
//
//import java.util.HashSet;
//import java.util.Scanner;
//public class test {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        HashSet<Student> students = new HashSet<>();
//
//        // 读取四个学生信息并添加到HashSet中
//        for (int i = 0; i < 4; i++) {
//            String name = scanner.next();
//            int age = scanner.nextInt();
//            students.add(new Student(name, age));
//        }
//
//        scanner.close();
//
//        // 输出HashSet中的学生对象
//        for (Student student : students) {
//            System.out.println(student);
//        }
//
//    }
//}
//// Student类
//class Student {
//    private String name;
//    private int age;
//
//    // 有参构造方法
//    public Student(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//
//    // 重写toString()方法
//    @Override
//    public String toString() {
//        return "Student{name=" + name + ", age=" + age + "}";
//    }
//
//    // 重写hashCode()方法
//    @Override
//    public int hashCode() {
//        return name.hashCode() + age;
//    }
//
//    // 重写equals()方法
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if (obj == null || getClass() != obj.getClass()) {
//            return false;
//        }
//        Student student = (Student) obj;
//        return age == student.age && name.equals(student.name);
//    }
//}