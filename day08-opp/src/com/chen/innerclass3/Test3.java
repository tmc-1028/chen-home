package com.chen.innerclass3;

import javax.swing.*;

public class Test3 {
    public static void main(String[] args) {
        //需求:创建一个登录窗口,窗口上只有一个登录按钮

        JFrame win = new JFrame("登录窗口");
        win.setSize(300,200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        win.add( panel);

        JButton btn = new JButton("登录");
        panel.add(btn);
//        btn.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                 System.out.println("登录成功!");
//            }
//        });
        //lambda表达式
        btn.addActionListener(e -> System.out.println("登录成功!"));


        win.setVisible(true);

    }
}
