package touge;

public class Wu {
    String theMa;
    int quantity;
    boolean likeSoup;

    public Wu(String theMa, int quantity, boolean likeSoup) {
        this.theMa = theMa;
        this.quantity = quantity;
        this.likeSoup = likeSoup;
    }

    public Wu(String theMa, int quantity) {
        this.theMa = theMa;
        this.quantity = quantity;
    }

    //无参构造方法
    public Wu() {

    }
}
