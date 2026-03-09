package qimo5;
import java.util.HashSet;
import java.util.Scanner;
public class Test1 {
    public static void main(String[] args){
        HashSet <Student> students=new HashSet<>();
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<4;i++){
            String name=sc.next();
            int age=sc.nextInt();
            students.add(new Student(name,age));
        }
        for(Student student:students){
            System.out.println(student);
        }

    }

}
class Student{
    private  String name;
    private int age;
    public Student(String name,int age){
        this.name=name;
        this.age=age;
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
    public  boolean equals(Object obj){
        Student student=(Student) obj;
        return student.age==age && name.equals(student.name);

    }
}
