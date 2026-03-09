package test;

public class Rectangle   extends Shape{
        private double length, width;
//带参数的构造方法
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }


//重写计算面积的方法
@Override
    public double getArea() {
            return length * width;
            }

            }