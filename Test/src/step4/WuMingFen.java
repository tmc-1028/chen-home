package step4;

public class WuMingFen {
    // 三个属性
    String theMa;      // 面码
    int quantity;      // 粉的分量(两)
    boolean likeSoup;  // 是否带汤

    // 三个参数的构造方法
    public WuMingFen(String theMa, int quantity, boolean likeSoup) {
        this.theMa = theMa;
        this.quantity = quantity;
        this.likeSoup = likeSoup;
    }

    // 两个参数的构造方法
    public WuMingFen(String theMa, int quantity) {
        this(theMa, quantity, false);
    }

    // 无参构造方法
    public WuMingFen() {
        this("酸辣", 2, true);
    }

    // check方法，用于查看粉是否符合要求
    public void check() {
        System.out.println("面码：" + theMa + "，粉的份量：" + quantity + "两，是否带汤：" + likeSoup);
    }
}
