package farm;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SmartFarmApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Smart Farm Monitoring System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            FarmPanel farmPanel = new FarmPanel();
            frame.setContentPane(farmPanel);

            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            farmPanel.start();
        });
    }
}

/**
 * 农场主面板：
 * - 保存所有实体
 * - 定时更新位置
 * - 计算 Drone 与 Cow 的距离
 * - 绘制地图与警报
 */
class FarmPanel extends JPanel {

    private final List<FarmEntity> entities = new ArrayList<>();
    private String alertMessage = "";
    private final Timer timer;

    public FarmPanel() {
        setBackground(new Color(230, 255, 230));

        // 初始化一些实体
        entities.add(new Cow("C1", "Cow Alice"));
        entities.add(new Cow("C2", "Cow Bob"));
        entities.add(new RobotFeeder("F1", "Feeder A"));
        entities.add(new DroneSurveyor("D1", "Drone 1"));

        // 每 1000ms 更新一次位置并重绘
        timer = new Timer(1000, e -> {
            updateEntities();
            checkAlerts();
            repaint();
        });
    }

    public void start() {
        timer.start();
    }

    private void updateEntities() {
        for (FarmEntity entity : entities) {
            entity.updatePosition();
        }
    }

    /**
     * 计算 Drone 与 Cow 的距离，小于 40 像素就给出警告
     */
    private void checkAlerts() {
        StringBuilder sb = new StringBuilder();

        // 找出所有 Cow 和 Drone
        List<Cow> cows = new ArrayList<>();
        List<DroneSurveyor> drones = new ArrayList<>();

        for (FarmEntity e : entities) {
            if (e instanceof Cow c) cows.add(c);
            if (e instanceof DroneSurveyor d) drones.add(d);
        }

        for (DroneSurveyor d : drones) {
            Point pd = d.getPosition();
            if (pd == null) continue;

            for (Cow c : cows) {
                Point pc = c.getPosition();
                if (pc == null) continue;

                double dx = pd.x - pc.x;
                double dy = pd.y - pc.y;
                double dist = Math.hypot(dx, dy);

                if (dist < 40) {
                    sb.append("WARNING: Drone ")
                            .append(d.getName())
                            .append(" too close to cow ")
                            .append(c.getName())
                            .append(" (")
                            .append(String.format("%.1f", dist))
                            .append(")\n");
                }
            }
        }

        alertMessage = sb.toString();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 简单画一些“农田”分块背景
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(new Color(210, 240, 210));
        int w = getWidth();
        int h = getHeight();
        for (int i = 0; i < w; i += 80) {
            g2.drawLine(i, 0, i, h);
        }
        for (int j = 0; j < h; j += 80) {
            g2.drawLine(0, j, w, j);
        }

        // 画所有实体（多态）
        for (FarmEntity e : entities) {
            e.draw(g);
        }

        // 在底部画警告文字
        if (!alertMessage.isEmpty()) {
            g.setColor(Color.RED);
            int y = getHeight() - 40;
            for (String line : alertMessage.split("\n")) {
                g.drawString(line, 20, y);
                y += 15;
            }
        }
    }
}
