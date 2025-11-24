package Lion;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        Keeper geoff = new Keeper("Geoff", "4392", 80);
        Lion simba   = new Lion("simba", 49, 30);
        Drone monitor1 = new Drone("monitor1", 128, 124);

        JFrame frame = new JFrame("Wildlife Reserve ...");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);





        // ========= 用匿名内部类创建一个“临时的” JPanel 来代替 MapPanel =========
        JPanel mapPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // 让每个对象自己画自己
                simba.draw(g);
                geoff.draw(g);
                monitor1.draw(g);
            }
        };



        // 把原来 MapPanel 构造函数里的设置搬过来
        mapPanel.setPreferredSize(new Dimension(600, 600));
        mapPanel.setBackground(Color.WHITE);

        frame.add(mapPanel);      // 把这个 panel 加到窗口里
        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);

        // ===== 报警系统 =====
        AlartSystem alert = new AlartSystem(60);




        // ===== 更新循环（你原来的 while(true)）=====
        while (true) {
            simba.updatePosition();
            geoff.updatePosition();
            monitor1.updatePosition();

            mapPanel.repaint();              // 重新画地图
            alert.checkFeeding(geoff, simba);

            // 稍微 sleep 一下，避免 CPU 100% 占满（可选）
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // ignore
            }
        }
    }
}
