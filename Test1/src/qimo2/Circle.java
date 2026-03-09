package qimo2;

 class Circle implements Shape{
    double r;
    public Circle(double r){
        this.r = r;
        System.out.print("创建了半径为" + r + "的圆\n");
    }
    public double area(){
        return Math.PI * r * r;
    }
}
