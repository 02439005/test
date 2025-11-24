package TargetGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class GamePanel extends JPanel {

    private int targetX;              // 靶子中心 x
    private int targetY;              // 靶子中心 y
    private int targetRadius = 30;    // 靶子半径
    private int score = 0;            // 分数
    private boolean running = false;  // 是否正在游戏
    private final Random random = new Random();
    private final Timer timer;

    public GamePanel() {
        setBackground(Color.WHITE);

        // 每 1000ms 随机移动一次靶子
        timer = new Timer(1000, e -> {
            if (running) {
                moveTarget();
                repaint();
            }
        });

        // 鼠标点击监听
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!running) return;

                int mx = e.getX();
                int my = e.getY();
                double dx = mx - targetX;
                double dy = my - targetY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance <= targetRadius) {
                    // 命中加分
                    score++;
                    moveTarget();
                    repaint();
                }
            }
        });
    }

    // 开始游戏：外面按钮会调用
    public void startGame() {
        running = true;
        moveTarget();
        timer.start();
        repaint();
    }

    // 重置分数：外面按钮会调用
    public void resetScore() {
        score = 0;
        repaint();
    }

    // 调整靶子半径：外面 JSlider 会调用
    public void setTargetRadius(int radius) {
        this.targetRadius = radius;
        repaint();
    }

    // 随机生成靶子位置
    private void moveTarget() {
        int padding = targetRadius + 10;
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        targetX = padding + random.nextInt(Math.max(1, w - 2 * padding));
        targetY = padding + random.nextInt(Math.max(1, h - 2 * padding));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // 画分数
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        g2.drawString("Score: " + score, 20, 30);

        if (!running) {
            g2.drawString("Click 'Start' to play",
                    getWidth() / 2 - 80,
                    getHeight() / 2);
            return;
        }

        // 画靶子（红色圆）
        int d = targetRadius * 2;
        g2.setColor(Color.RED);
        g2.fillOval(targetX - targetRadius, targetY - targetRadius, d, d);

        g2.setColor(Color.BLACK);
        g2.drawOval(targetX - targetRadius, targetY - targetRadius, d, d);
    }
}
