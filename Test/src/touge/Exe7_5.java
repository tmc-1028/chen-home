package touge;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Exe7_5 extends JFrame {
    JScrollPane scrollPane;

    Exe7_5() {
        super("显示图片");
        setSize(400, 300);
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        // ########## start ##########

        // 创建左侧面板，使用GridLayout布局
        JPanel leftPanel = new JPanel(new GridLayout(3, 1));

        // 创建三个按钮
        JButton showScrollButton = new JButton("显示滚动条");
        JButton hideScrollButton = new JButton("不显示滚动条");
        JButton randomScrollButton = new JButton("随时显示滚动条");

        // 添加按钮到左侧面板
        leftPanel.add(showScrollButton);
        leftPanel.add(hideScrollButton);
        leftPanel.add(randomScrollButton);

        // 创建右侧的标签，用于显示图片
        JLabel imageLabel = new JLabel();
        // 加载图片
        ImageIcon icon = new ImageIcon("Java.png"); // 假设图片文件名为Java.png
        imageLabel.setIcon(icon);

        // 创建滚动面板，包含图片标签
        scrollPane = new JScrollPane(imageLabel);

        // 设置默认显示滚动条
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        // 添加按钮事件监听器
        showScrollButton.addActionListener(e -> {
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        });

        hideScrollButton.addActionListener(e -> {
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        });

        randomScrollButton.addActionListener(e -> {
            // 随机设置滚动条显示状态
            if (Math.random() > 0.5) {
                scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            } else {
                scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
                scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            }
        });

        // 将左侧面板和滚动面板添加到内容面板
        contentPane.add(leftPanel, BorderLayout.WEST);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        // ########## end ##########
        setVisible(true);
    }

    public static void main(String[] args) {
        Exe7_5 application = new Exe7_5();
        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}