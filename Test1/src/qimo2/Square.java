package qimo2;

 class Square implements Shape{
    double a;
    public Square(double a){
        this.a=a;
        System.out.print("创建了边长为" + a + "的正方形\n");
    }
    public double area(){
        return a*a;
    }
}
