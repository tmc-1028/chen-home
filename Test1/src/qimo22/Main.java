package qimo22;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double r=sc.nextDouble();
        Square a1=new Square(a);
        Circle r1=new Circle(r);
        double a2=a1.area();
        double r2=r1.area();
        System.out.printf("正方形的面积为%.2f\n",a2);
        System.out.printf("圆的面积为%.2f\n",r2);


    }
}
interface Shape{
    double area();
}
class Square implements Shape{
    double a;
    public Square(double a){
        this.a=a;
        System.out.println("创建了边长为"+a+"的正方形");
    }
   public double area(){
        return a*a;
    }
}
class Circle implements Shape{
    double r;
    public  Circle(double r){
        this.r=r;
        System.out.println("创建了半径为"+r+"的圆");
    }
    public  double area(){
        return Math.PI*r*r;
    }
}
