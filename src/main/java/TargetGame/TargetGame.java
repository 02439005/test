package TargetGame;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class TargetGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // ===== 1. 创建窗口 =====
            JFrame frame = new JFrame("Click the Target Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // ===== 2. 主面板：3 行 1 列，上-中-下 =====
            JPanel mainPanel = new JPanel(new GridLayout(3, 1));

            // ===== 3. 顶部按钮区域 =====
            JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
            JButton startButton = new JButton("Start");
            JButton resetButton = new JButton("Reset Score");
            buttonPanel.add(startButton);
            buttonPanel.add(resetButton);

            // ===== 4. 中间游戏区域：GamePanel（刚刚写的那个类）=====
            GamePanel gamePanel = new GamePanel();

            // ===== 5. 底部滑块区域 =====
            JPanel sliderPanel = new JPanel(new BorderLayout());
            JLabel sliderLabel = new JLabel("Target Size:", SwingConstants.CENTER);
            JSlider sizeSlider = new JSlider(20, 120, 60); // 最小20, 最大120, 初始60
            sizeSlider.setMajorTickSpacing(20);
            sizeSlider.setMinorTickSpacing(10);
            sizeSlider.setPaintTicks(true);
            sizeSlider.setPaintLabels(true);

            sliderPanel.add(sliderLabel, BorderLayout.NORTH);
            sliderPanel.add(sizeSlider, BorderLayout.CENTER);

            // 把三个面板加到 mainPanel
            mainPanel.add(buttonPanel);  // 第一行：按钮
            mainPanel.add(gamePanel);    // 第二行：游戏区
            mainPanel.add(sliderPanel);  // 第三行：滑块

            frame.setContentPane(mainPanel);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // ===== 6. 按钮事件（JButton） =====
            startButton.addActionListener(e -> gamePanel.startGame());
            resetButton.addActionListener(e -> gamePanel.resetScore());

            // ===== 7. 滑块事件（JSlider） =====
            sizeSlider.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    int value = sizeSlider.getValue();
                    gamePanel.setTargetRadius(value / 2); // 把滑块值转换成半径
                }
            });
        });
    }
}
