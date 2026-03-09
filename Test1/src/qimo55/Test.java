package qimo55;

import java.util.HashSet;
import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        HashSet<Student> s=new HashSet<>();
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            String name =sc.next();
            int age=sc.nextInt();
            s.add(new Student(name,age));
        }
        for(Student a:s){
            System.out.println(a);
        }


    }



}
class Student{
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString(){
        return "Student{name=" + name + ", age=" + age + "}";
    }
    @Override
    public int hashCode(){
        return name.hashCode()+age;
    }
    @Override
    public boolean equals(Object object){
        Student o=(Student) object;
        return age==o.age && name.equals(o.name);


    }
}
