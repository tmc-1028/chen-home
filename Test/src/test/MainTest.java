
package test;
import java.util.Scanner;
/*主程序类*/
public class MainTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //输入柱体底部的圆的半径，计算高为10的柱体的体积
        double radius;
        radius = sc.nextDouble();

        Circle circle = new Circle(radius);
        Pillar pillar1 = new Pillar(circle, 10);
        System.out.printf("%.2f\n",pillar1.getVolume());

        //输入柱体底部的矩形的长和宽，计算高为10的柱体的体积
        double  width, length;
        length = sc.nextDouble();
        width = sc.nextDouble();

        Rectangle rec = new Rectangle(length,width);
        //以rec为底、高为10，创建柱体对象pillar2
        Pillar pillar2 = new Pillar(rec, 10);
        System.out.printf("%.2f\n",pillar2.getVolume());

        sc.close();
    }
}
