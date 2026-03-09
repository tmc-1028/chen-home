package test;

public class Pillar {
    Shape bottom;    //柱体的底
    double height;   //柱体的高
    //构造方法
    Pillar(Shape bottom, double height){
        this.bottom = bottom;
        this.height = height;
    }
    //计算体积
    public double getVolume() {
        return bottom.getArea()*height;
    }
}
