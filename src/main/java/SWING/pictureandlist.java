package SWING;

import javax.swing.*;
import java.awt.*;

public class pictureandlist {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { // 确保 GUI 创建在 EDT（事件分发线程）中

            // ===== 1. 创建窗口 =====
            JFrame frame = new JFrame("People + Pictures Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // ===== 2. 创建 600x600 的主 panel =====
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setPreferredSize(new Dimension(600, 600));

            // ===== 3. 创建 People 数据（有的有图片，有的没有） =====
            People[] people = new People[]{
                    new People("Arlo", null),  // 没有图片
                    new People("Cosmo",
                            "https://images.hdqwalls.com/wallpapers/warhammer-40000-hc.jpg"), // 有图片
                    new People("Elmo",
                            "https://cdn.vox-cdn.com/thumbor/J9E-UBSjWva5riTR2w8H4xt7DK8=/0x0:1920x1080/2420x1613/filters:focal(807x387:1113x693)/cdn.vox-cdn.com/uploads/chorus_image/image/71942368/VyQt92j.0.png"), // 有图片
                    new People("Hugo", null),
                    new People("Jethro", null),
                    new People("Lazlo", null),
                    new People("Milo", null),
                    new People("Nemo", null)
            };

            // ===== 4. 创建 JList（垂直），数据类型是 People =====
            JList<People> peopleList = new JList<>(people);
            peopleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            peopleList.setLayoutOrientation(JList.VERTICAL);
            peopleList.setVisibleRowCount(5);

            JScrollPane listScrollPane = new JScrollPane(peopleList);
            JPanel leftPanel = new JPanel(new BorderLayout());
            leftPanel.add(listScrollPane, BorderLayout.NORTH);
            mainPanel.add(leftPanel, BorderLayout.WEST);
// ===== 5. 中间“画面区”用 CardLayout =====
            CardLayout cardLayout = new CardLayout();
            JPanel displayPanel = new JPanel(cardLayout);







// 为每一个 People 创建一张“卡片”
            for (People p : people) {
                displayPanel.add(p.createDisplayPanel(400, 250), p.getName());
            }

// 默认显示第一个
            peopleList.setSelectedIndex(0);
            cardLayout.show(displayPanel, people[0].getName());

// 把画面区放到中间
            mainPanel.add(displayPanel, BorderLayout.CENTER);

// ===== 6. 选择不同 People 时切换卡片 =====
            peopleList.addListSelectionListener(e -> {
                People selected = peopleList.getSelectedValue();
                if (selected != null) {
                    cardLayout.show(displayPanel, selected.getName());
                }
            });







            // ===== 7. 显示窗口 =====
            frame.setContentPane(mainPanel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
