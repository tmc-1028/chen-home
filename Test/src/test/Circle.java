package test;

public class Circle extends Shape{
    private double radius;
    Circle(double radius){
        this.radius = radius;
    }
    //重写getArea()方法
    @Override
    public double getArea() {
        return  3.14*radius*radius;
    }
}
