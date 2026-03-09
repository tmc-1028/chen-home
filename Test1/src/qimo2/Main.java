package qimo2;


import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double r = sc.nextDouble();
        Square s1 = new Square(a);
        Circle c1 = new Circle(r);
        double circleArea = c1.area();
        double squareArea = s1.area();

        System.out.printf("正方形的面积为：%.2f\n", squareArea);
        System.out.printf("圆的面积为：%.2f\n", circleArea);
    }
}
