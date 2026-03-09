package qimo3;
import java.util.Scanner;

class Ticket extends Thread {
    private static int n; // 总票数
    public Ticket(String name) {
        super(name);
    }
    @Override
    public void run() {
        synchronized (Ticket.class) {
            while (n >= 1) {
                // 判断当前窗口是否可以卖票
                boolean canSell = false;
                if (getName().equals("窗口1") && n % 2 == 0) {
                    canSell = true;
                } else if (getName().equals("窗口2") && n % 2 != 0) {
                    canSell = true;
                }

                if (canSell) {
                    System.out.println(getName() + "正在售卖第" + n + "张票");
                    n--;
                }
                // 通知其他线程
                Ticket.class.notifyAll();
                // 如果还有票，当前线程等待
                if (n >= 1) {
                    try {
                        Ticket.class.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            // 票卖完后唤醒所有线程结束程序
            Ticket.class.notifyAll();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        sc.close();
        new Ticket("窗口1").start();
        new Ticket("窗口2").start();
    }
}